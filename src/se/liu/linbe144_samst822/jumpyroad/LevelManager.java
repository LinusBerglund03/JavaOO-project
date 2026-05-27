package se.liu.linbe144_samst822.jumpyroad;

import se.liu.linbe144_samst822.jumpyroad.segments.AbstractSegment;
import se.liu.linbe144_samst822.jumpyroad.segments.SegmentGenerator;
import se.liu.linbe144_samst822.jumpyroad.tiles.AbstractTile;
import se.liu.linbe144_samst822.jumpyroad.tiles.Asphalt;
import se.liu.linbe144_samst822.jumpyroad.tiles.Grass;
import se.liu.linbe144_samst822.jumpyroad.tiles.TileTypes;
import se.liu.linbe144_samst822.jumpyroad.tiles.Tree;
import se.liu.linbe144_samst822.jumpyroad.tiles.Water;

import java.awt.*;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Random;

/**
 * The controller responsible for managing the procedural generation of the world.
 * It handles the conversion of blueprints into physical tiles, maintains the
 * active tile buffer, and provides collision detection services.
 */
public class LevelManager
{
    private static final int SCREEN_ROWS = GamePanel.MAX_SCREEN_ROW;
    private static final int SCREEN_COLS = GamePanel.MAX_SCREEN_COL;
    private static final int SCREEN_ROW_BUFFER = 2;

    private static final Random RANDOM = new Random();

    private static final int PERCENTAGE_MAX = 100;

    /** A 2D array of instantiated tiles currently eligible for rendering. */
    private AbstractTile[][] viewableBoard = new AbstractTile[SCREEN_ROWS + SCREEN_ROW_BUFFER][SCREEN_COLS];

    /** A sliding window buffer containing upcoming rows for the infinite map. */
    private Deque<AbstractTile[]> bufferedBoard = new ArrayDeque<>();

    /** The Y-coordinate for the next row to be generated in world-space. */
    private int nextRowY;

    /** Tracks vertical camera movement to determine when a new row should be added to the buffer. */
    private int pixelsSinceLastRow = 0;

    private final GamePanel gamePanel;
    private Board board;

    private int tileSize;

    private SegmentGenerator segmentGenerator;

    public LevelManager(final GamePanel gamePanel) {
	this.gamePanel = gamePanel;
	board = new Board();
	tileSize = gamePanel.getTileSize();
	segmentGenerator = new SegmentGenerator();
	nextRowY = SCREEN_ROWS * tileSize; // Bottom of screen

	// Load start screen
	addSegmentLayoutToBuffer(segmentGenerator.generateStartSegment().getSegment());
	GameLogger.LOGGER.info("Start segment loaded and buffred.");

	updateViewableBoard();
    }

    /**
     * Triggers the logic to remove off-screen rows and generate new ones
     * when the camera has scrolled past a tile's worth of distance.
     */
    public void update(){
	pixelsSinceLastRow += gamePanel.getCameraSpeed();

	// Camera has moved one tile (remove and generate new)
	if (pixelsSinceLastRow >= tileSize){
	    pixelsSinceLastRow -= tileSize;
	    bufferedBoard.removeFirst();

	    // Generate new segment if segment is almost over
	    final int rowsBuffer = 3;
	    if (bufferedBoard.size() < SCREEN_ROWS + rowsBuffer){
		AbstractSegment segment = segmentGenerator.generateSegmentLayout();
		addSegmentLayoutToBuffer(segment.getSegment());

		GameLogger.LOGGER.info("Added new segment of type: " + segment.getClass().getSimpleName());
	    }

	    updateViewableBoard();
	}
    }

    public void draw(Graphics g, int cameraY){
	Graphics2D g2 = (Graphics2D) g;

	board.draw(g2, viewableBoard, cameraY);
    }

    /**
     * Translates a blueprint row of {@link TileTypes} into instantiated {@link AbstractTile} objects.
     * Assigns absolute world coordinates to each tile during instantiation.
     * @param rowLayout An array of tile types defining the row's structure.
     * @return An array of physical Tile objects.
     */
    public AbstractTile[] addBlueprintRowToBoard(TileTypes[] rowLayout){
	AbstractTile[] row = new AbstractTile[SCREEN_COLS];

	TileTypes rowType = rowLayout[0];

	for (int tile = 0; tile < SCREEN_COLS; tile++) {
	    switch (rowLayout[tile]){
		case GRASS -> row[tile] = new Grass(gamePanel, tile * tileSize, nextRowY);
		case TREE -> row[tile] = new Tree(gamePanel, tile * tileSize, nextRowY);
		case WATER -> row[tile] = new Water(gamePanel, tile * tileSize, nextRowY);
		case ASPHALT -> row[tile] = new Asphalt(gamePanel, tile * tileSize, nextRowY);
		case null, default -> throw new IllegalStateException(
			"Unexpected or null TileType encountered: " + rowLayout[tile]);
	    }
	}

	// Spawn cars
	if (rowType == TileTypes.ASPHALT){
	    final int percentChance = 70;
	    if (RANDOM.nextInt(PERCENTAGE_MAX) < percentChance){
		boolean startLeft = RANDOM.nextBoolean();

		int xDisplacement = RANDOM.nextInt(0, tileSize * 2);
		int startX = startLeft ? -tileSize  + xDisplacement: gamePanel.getWidth() + tileSize - xDisplacement;

		Direction dir = startLeft ? Direction.RIGHT : Direction.LEFT;

		final int minCarSpeed = 1;
		final int maxCarSpeed = 3;
		int speed = RANDOM.nextInt(minCarSpeed, maxCarSpeed);

		gamePanel.getHazardManager().spawnCar(startX, nextRowY, speed, dir);
	    }
	}

	nextRowY -= tileSize;

	return row;
    }


    public void addSegmentLayoutToBuffer(TileTypes[][] layout){
	// Read the blueprint backwards (from bottom row to top row)
	for (int i = layout.length - 1; i >= 0; i--) {
	    bufferedBoard.add(addBlueprintRowToBoard(layout[i]));
	}
    }

    public void updateViewableBoard() {
	int rowIndex = viewableBoard.length - 1;

	for (AbstractTile[] row : bufferedBoard) {

	    if (rowIndex < 0) {
		break;
	    }

	    viewableBoard[rowIndex] = row;
	    rowIndex--;
	}
    }

    /**
     * Validates if a specific world-space coordinate is blocked by a solid tile.
     * @param targetX The target horizontal pixel coordinate.
     * @param targetY The target vertical pixel coordinate.
     * @return True if the destination tile has collision enabled.
     */
    public boolean isTileBlocked(int targetX, int targetY){
	int col = targetX / tileSize;

	// Outside the map
	if (col < 0 || col >= GamePanel.MAX_SCREEN_COL) {
	    return true;
	}

	for (final AbstractTile[] abstractTiles : viewableBoard) {
	    if (abstractTiles[0] != null && abstractTiles[0].getWorldY() == targetY) {
		return abstractTiles[col].isCollision();
	    }
	}

	return true; // Player is jumping off screen
    }

    /**
     * Returns the {@code TileType} at a given world coordinate
     */
    public TileTypes getTileTypeAt(int worldX, int worldY){
	int col = worldX / tileSize;


	final int cameraOffset = gamePanel.getCameraOffset();
	int row = (worldY + cameraOffset) / tileSize;

	// Säkerhetskontroll så vi inte går utanför arrayen
	if (col < 0 || col >= SCREEN_COLS || row < 0 || row >= cameraOffset) {
	    return null;
	}
	return viewableBoard[row + 1][col].getTileType();
    }
}

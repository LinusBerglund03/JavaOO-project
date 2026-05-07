package se.liu.linbe144_samst822.jumpyroad;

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

public class LevelManager
{
    private static final int SCREEN_ROWS = GamePanel.MAX_SCREEN_ROW;
    private static final int SCREEN_COLS = GamePanel.MAX_SCREEN_COL;

    private GamePanel gamePanel;
    private Board board;

    private int tileSize;
    private int nextRowY;
    private int pixelsScrolledSinceLastRow = 0;

    Random random = new Random();

    /** A 2D array of tiles sent to Board to draw */
    private AbstractTile[][] viewableBoard = new AbstractTile[SCREEN_ROWS + 2][SCREEN_COLS];
    private Deque<AbstractTile[]> buffredBoard = new ArrayDeque<>();

    private SegmentGenerator segmentGenerator;
    private TileTypes[][] segmentBlueprint;

    public LevelManager(GamePanel gamePanel) {
	this.gamePanel = gamePanel;
	board = new Board(gamePanel);
	tileSize = gamePanel.getTileSize();
	segmentGenerator = new SegmentGenerator(gamePanel);
	nextRowY = SCREEN_ROWS * tileSize; // Bottom of screen

	// Load start screen
	addSegmentLayoutToBuffer(segmentGenerator.generateStartSegment().getSegment());

	updateViewableBoard();
    }

    public void update(){
	int cameraY = gamePanel.getCameraOffset();

	pixelsScrolledSinceLastRow += gamePanel.getCameraSpeed();
	// Camera has moved one tile (remove and generate new)
	if (pixelsScrolledSinceLastRow >= tileSize){
	    pixelsScrolledSinceLastRow = 0;
	    buffredBoard.removeFirst();

	    if (buffredBoard.size() < SCREEN_ROWS + 3){
		addSegmentLayoutToBuffer(segmentGenerator.generateSegmentLayout().getSegment());
	    }

	    updateViewableBoard();

	}
    }

    public void draw(Graphics g, int cameraY){
	Graphics2D g2 = (Graphics2D) g;

	board.draw(g2, viewableBoard, cameraY);
    }

    /**
     * Generates a row of tiles based on a row layout of tile types
     * */
    public AbstractTile[] blueprintRowToBoard(TileTypes[] rowLayout){
	AbstractTile[] row = new AbstractTile[SCREEN_COLS];

	for (int tile = 0; tile < SCREEN_COLS; tile++) {
	    switch (rowLayout[tile]){
		case GRASS -> row[tile] = new Grass(gamePanel, tile * tileSize, nextRowY);
		case TREE -> row[tile] = new Tree(gamePanel, tile * tileSize, nextRowY);
		case WATER -> row[tile] = new Water(gamePanel, tile * tileSize, nextRowY);
		case ASPHALT -> row[tile] = new Asphalt(gamePanel, tile * tileSize, nextRowY);
		case null, default -> System.out.println("default/null"); // Placeholder
	    }
	}
	nextRowY -= tileSize;
	return row;
    }


    public void addSegmentLayoutToBuffer(TileTypes[][] layout){
	// Read the blueprint backwards (from bottom row to top row)
	for (int i = layout.length - 1; i >= 0; i--) {
	    buffredBoard.add(blueprintRowToBoard(layout[i]));
	}
    }

    public void updateViewableBoard() {
	int rowIndex = viewableBoard.length - 1;

	for (AbstractTile[] row : buffredBoard) {

	    if (rowIndex < 0) {
		break;
	    }

	    viewableBoard[rowIndex] = row;
	    rowIndex--;
	}
    }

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
}

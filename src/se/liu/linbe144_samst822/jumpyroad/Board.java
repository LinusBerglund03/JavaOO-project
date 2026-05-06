package se.liu.linbe144_samst822.jumpyroad;

import se.liu.linbe144_samst822.jumpyroad.segments.Forrest;
import se.liu.linbe144_samst822.jumpyroad.segments.StartSegment;
import se.liu.linbe144_samst822.jumpyroad.tiles.AbstractTile;
import se.liu.linbe144_samst822.jumpyroad.tiles.Asphalt;
import se.liu.linbe144_samst822.jumpyroad.tiles.Grass;
import se.liu.linbe144_samst822.jumpyroad.tiles.TileTypes;
import se.liu.linbe144_samst822.jumpyroad.tiles.Tree;
import se.liu.linbe144_samst822.jumpyroad.tiles.Water;

import java.awt.*;

/**
 * Manages the static environment grid for the game.
 * Responsible for generating, storing, and rendering the 2D array
 * of tiles that make up the background and physical map.
 */
public class Board
{

    private final int MAX_BOARD_LENGTH = 60;

    GamePanel gamePanel;
    private int tileScale;

    private AbstractTile[][] board;
    private TileTypes[][] boardLayout;


    public Board(GamePanel gamePanel) {
	this.gamePanel = gamePanel;
	tileScale = gamePanel.getTileSize();

	board = new AbstractTile[GamePanel.MAX_SCREEN_ROW][GamePanel.MAX_SCREEN_COL];
	boardLayout = new TileTypes[GamePanel.MAX_SCREEN_ROW][GamePanel.MAX_SCREEN_COL];

	// Segment creation
	StartSegment start = new StartSegment(gamePanel);
	boardLayout = start.getSegment();

	Forrest forrest = new Forrest(gamePanel);

	appendLayout(forrest.getSegment());

	layoutToBoard(boardLayout);
	System.out.println(forrest);
    }

    /**
     * Appends the layout to the boards layout
     */
    public void appendLayout(TileTypes[][] layout){
	// To be implemented!!
	// For now only copys layout to boardlayout
	boardLayout = layout;
    }

    /**
     * Convers board layout to the board (AbstractTile[][])
     * <p>
     * Essentialy reads the board layout and places the ccorrect tile at that coordinate
     */
    public void layoutToBoard(TileTypes[][] boardLayout){
	for (int row = 0; row < boardLayout.length; row++) {
	    for (int col = 0; col < boardLayout[row].length; col++) {
		switch (boardLayout[row][col]){
		    case GRASS -> board[row][col] = new Grass(gamePanel, col * tileScale, row * tileScale);
		    case TREE -> board[row][col] = new Tree(gamePanel, col * tileScale, row * tileScale);
		    case WATER -> board[row][col] = new Water(gamePanel, col * tileScale, row * tileScale);
		    case ASPHALT -> board[row][col] = new Asphalt(gamePanel, col * tileScale, row * tileScale);
		    case null, default -> System.out.println("default/null"); // Placeholder
		}

	    }
	}
    }

    /**
     * Renders all active tiles in the 2D grid onto the screen.
     *
     * @param g The Graphics object used for drawing.
     */
    public void draw(Graphics g, int cameraY){
	Graphics2D g2 = (Graphics2D) g;
	for (int row = 0; row < GamePanel.MAX_SCREEN_ROW; row++) {
	    for (int col = 0; col < GamePanel.MAX_SCREEN_COL; col++) {
		board[row][col].draw(g2, cameraY);
	    }
	}
    }



    public boolean isTileBlocked(int targetX, int targetY){
	int col = targetX / tileScale;
	int row = targetY / tileScale;

	if ( col < 0 || col >= GamePanel.MAX_SCREEN_COL || row < 0 || row >= GamePanel.MAX_SCREEN_ROW){
	    return true;
	}

	return board[row][col].isCollision();
    }
}

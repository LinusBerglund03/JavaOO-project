package se.liu.linbe144_samst822.jumpyroad;

import se.liu.linbe144_samst822.jumpyroad.segments.StartSegment;
import se.liu.linbe144_samst822.jumpyroad.tiles.AbstractTile;
import se.liu.linbe144_samst822.jumpyroad.tiles.Grass;
import se.liu.linbe144_samst822.jumpyroad.tiles.TileTypes;

import java.awt.*;

/**
 * Manages the static environment grid for the game.
 * Responsible for generating, storing, and rendering the 2D array
 * of tiles that make up the background and physical map.
 */
public class Board
{
    GamePanel gamePanel;
    private int tileScale;

    private AbstractTile[][] board;
    private TileTypes[][] boardLayout;


    public Board(GamePanel gamePanel) {
	this.gamePanel = gamePanel;
	tileScale = gamePanel.getTileSize();

	board = new AbstractTile[GamePanel.MAX_SCREEN_COL][GamePanel.MAX_SCREEN_ROW];
	boardLayout = new TileTypes[GamePanel.MAX_SCREEN_COL][GamePanel.MAX_SCREEN_ROW];

	StartSegment start = new StartSegment(gamePanel);
	boardLayout = start.generateSegment();

	appendLayout(start.getSegment());
	layoutToBoard(boardLayout);
	System.out.println(start);
    }
    
    public void appendLayout(TileTypes[][] layout){
	boardLayout = layout;
    }
    
    public void layoutToBoard(TileTypes[][] boardLayout){
	for (int row = 0; row < boardLayout.length; row++) {
	    for (int col = 0; col < boardLayout[row].length; col++) {
		board[col][row] = new Grass(gamePanel, false, col * tileScale, row * tileScale);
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
		board[col][row].draw(g2, cameraY);
	    }
	}
    }


}

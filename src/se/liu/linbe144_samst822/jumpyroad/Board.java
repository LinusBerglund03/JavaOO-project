package se.liu.linbe144_samst822.jumpyroad;

import se.liu.linbe144_samst822.jumpyroad.tiles.AbstractTile;
import se.liu.linbe144_samst822.jumpyroad.tiles.Grass;

import java.awt.*;


/**
 * Manages the static environment grid for the game.
 * Responsible for generating, storing, and rendering the 2D array
 * of tiles that make up the background and physical map.
 */
public class Board
{
    GamePanel gamePanel;
    private AbstractTile[][] board;
    private int tileScale;

    public Board(GamePanel gamePanel) {
	this.gamePanel = gamePanel;
	tileScale = gamePanel.getTileSize();
	board = new AbstractTile[GamePanel.MAX_SCREEN_COL][GamePanel.MAX_SCREEN_ROW];
	fillStartWithTiles();
    }

    /**
     * Fills the 2D board array with the initial layout of tiles.
     * Currently populates the entire screen with safe Grass tiles.
     */
    public void fillStartWithTiles(){
	for (int row = 0; row < GamePanel.MAX_SCREEN_ROW; row++) {
	    for (int col = 0; col < GamePanel.MAX_SCREEN_COL; col++) {
		board[col][row] = new Grass(gamePanel,false, col * tileScale, row * tileScale);
		System.out.println(tileScale);
		System.out.println(board[col][row] + " x: " + col * tileScale + " y: " + row * tileScale);
	    }
	}
    }

    /**
     * Renders all active tiles in the 2D grid onto the screen.
     *
     * @param g The Graphics object used for drawing.
     */
    public void draw(Graphics g){
	Graphics2D g2 = (Graphics2D) g;
	for (int row = 0; row < GamePanel.MAX_SCREEN_ROW; row++) {
	    for (int col = 0; col < GamePanel.MAX_SCREEN_COL; col++) {
		board[col][row].draw(g2);
	    }
	}
    }




}

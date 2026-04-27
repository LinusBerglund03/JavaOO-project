package se.liu.linbe144_samst822.jumpyroad;

import se.liu.linbe144_samst822.jumpyroad.entities.AbstractEntity;
import se.liu.linbe144_samst822.jumpyroad.tiles.AbstractTile;
import se.liu.linbe144_samst822.jumpyroad.tiles.Grass;
import se.liu.linbe144_samst822.jumpyroad.tiles.TileTypes;

import java.awt.*;

public class Board
{
    GamePanel gamePanel;
    private AbstractTile[][] board;
    private int tileScale = gamePanel.getTileSize();

    public Board(GamePanel gamePanel) {
	this.gamePanel = gamePanel;
	board = new AbstractTile[GamePanel.MAX_SCREEN_COL][GamePanel.MAX_SCREEN_ROW];
	fillStartWithTiles();
    }

    public void fillStartWithTiles(){
	for (int row = 0; row < GamePanel.MAX_SCREEN_ROW; row++) {
	    for (int col = 0; col < GamePanel.MAX_SCREEN_COL; col++) {
		board[col][row] = new Grass(false, col * tileScale, row * tileScale);
		System.out.println(tileScale);
		System.out.println(board[col][row] + " x: " + col * tileScale + " y: " + row * tileScale);
	    }
	}
    }

    public void draw(Graphics g){
	Graphics2D g2 = (Graphics2D) g;
	for (int row = 0; row < GamePanel.MAX_SCREEN_ROW; row++) {
	    for (int col = 0; col < GamePanel.MAX_SCREEN_COL; col++) {
		board[col][row].draw(g2);
	    }
	}
    }




}

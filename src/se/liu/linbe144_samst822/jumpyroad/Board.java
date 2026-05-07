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
import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Manages the static environment grid for the game.
 * Responsible for generating, storing, and rendering the 2D array
 * of tiles that make up the background and physical map.
 */
public class Board
{
    GamePanel gamePanel;
    private int tileScale;

    private Deque<AbstractTile[][]> board = new ArrayDeque<>();

    public Board(GamePanel gamePanel) {
	this.gamePanel = gamePanel;
	tileScale = gamePanel.getTileSize();
    }


    /**
     * Renders all active tiles in the 2D grid onto the screen.
     *
     * @param g The Graphics object used for drawing.
     */
    public void draw(Graphics2D g2, AbstractTile[][] visibleTiles, int cameraY) {
	for (int row = 0; row < visibleTiles.length; row++) {
	    for (int col = 0; col < visibleTiles[row].length; col++) {
		if (visibleTiles[row][col] != null) {
		    visibleTiles[row][col].draw(g2, cameraY);
		}
	    }
	}
    }
}

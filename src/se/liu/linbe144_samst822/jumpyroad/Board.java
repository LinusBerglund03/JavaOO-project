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
    private Deque<AbstractTile[][]> board = new ArrayDeque<>();

    public Board(GamePanel gamePanel) {
	this.gamePanel = gamePanel;
    }

    /**
     * Renders all active tiles in the 2D grid onto the screen.
     *
     * @param g The Graphics object used for drawing.
     */
    public void draw(Graphics2D g2, AbstractTile[][] visibleTiles, int cameraY) {
	for (final AbstractTile[] visibleTile : visibleTiles) {
	    for (final AbstractTile abstractTile : visibleTile) {
		if (abstractTile != null) {
		    abstractTile.draw(g2, cameraY);
		}
	    }
	}
    }
}

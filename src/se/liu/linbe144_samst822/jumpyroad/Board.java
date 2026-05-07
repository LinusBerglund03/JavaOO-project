package se.liu.linbe144_samst822.jumpyroad;

import se.liu.linbe144_samst822.jumpyroad.tiles.AbstractTile;

import java.awt.*;
import java.util.ArrayDeque;
import java.util.Deque;

/**
 * The rendering layer for the environment.
 * Responsible for receiving the active window of tiles from the LevelManager
 * and drawing them onto the screen.
 */
public class Board
{
    GamePanel gamePanel;

    public Board(GamePanel gamePanel) {
	this.gamePanel = gamePanel;
    }

    /**
     * Iterates through the provided tiles and calls their individual draw methods.
     * @param g2           The graphics context.
     * @param visibleTiles The current window of tiles to render.
     * @param cameraY      The global camera offset for coordinate translation.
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

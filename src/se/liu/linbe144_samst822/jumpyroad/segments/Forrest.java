package se.liu.linbe144_samst822.jumpyroad.segments;

import se.liu.linbe144_samst822.jumpyroad.GamePanel;
import se.liu.linbe144_samst822.jumpyroad.tiles.TileTypes;

/**
 * Generates a dense forest biome blueprint.
 * Fills the segment with trees but ensures a safe grass path through the center.
 */
public class Forrest extends AbstractSegment
{


    public Forrest(GamePanel gamePanel) {
	super(gamePanel, SegmentTypes.FORREST);
	generateSegment();
    }

    @Override public void generateSegment() {
	// Fill with trees
	for (int row = 0; row < segmentLenght; row++) {
	    for (int col = 0; col < segmentWidth; col++) {
		segment[row][col] = TileTypes.TREE;
	    }
	}

	for (int row = 0; row < segmentLenght; row++) {
	    segment[row][segmentWidth/2] = TileTypes.GRASS;
	}
    }
}

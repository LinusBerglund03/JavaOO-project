package se.liu.linbe144_samst822.jumpyroad.segments;

import se.liu.linbe144_samst822.jumpyroad.GamePanel;
import se.liu.linbe144_samst822.jumpyroad.tiles.TileTypes;

/**
 * Generates a river biome blueprint.
 * Currently fills the segment with water and a temporary safe path.
 */
public class River extends AbstractSegment
{
    public River(final GamePanel gamePanel) {
	super(gamePanel, SegmentTypes.RIVER);
	generateSegment();
    }

    @Override public void generateSegment() {
	for (int row = 0; row < segmentLenght; row++) {
	    for (int col = 0; col < segmentWidth; col++) {
		segment[row][col] = TileTypes.WATER;
	    }
	}

	for (int row = 0; row < segmentLenght; row++) {
	    segment[row][segmentWidth/2] = TileTypes.GRASS;
	}
    }
}

package se.liu.linbe144_samst822.jumpyroad.segments;

import se.liu.linbe144_samst822.jumpyroad.GamePanel;
import se.liu.linbe144_samst822.jumpyroad.tiles.TileTypes;

/**
 * Generates a road biome blueprint.
 * Fills the segment with asphalt tiles for vehicle traffic.
 */
public class Road extends AbstractSegment
{
    public Road(final GamePanel gamePanel) {
	super(gamePanel, SegmentTypes.FORREST);
	generateSegment();
    }

    @Override public void generateSegment() {
	for (int row = 0; row < segmentLenght; row++) {
	    for (int col = 0; col < segmentWidth; col++) {
		segment[row][col] = TileTypes.ASPHALT;
	    }
	}
    }
}

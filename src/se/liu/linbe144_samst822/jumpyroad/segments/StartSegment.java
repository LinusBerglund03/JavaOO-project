package se.liu.linbe144_samst822.jumpyroad.segments;

import se.liu.linbe144_samst822.jumpyroad.GamePanel;
import se.liu.linbe144_samst822.jumpyroad.tiles.TileTypes;

/**
 * Generates the initial starting area for the player.
 * Creates a safe grass zone with tree borders, water hazards, and a starting road.
 */
public class StartSegment extends AbstractSegment
{
    public StartSegment(final GamePanel gamePanel) {
	super(gamePanel, SegmentTypes.START);
	generateSegment();
    }

    /**
     * Populates the starting segment with a fixed layout of grass, trees, water, and asphalt.
     */
    private void fillStartWithTiles(){
	System.out.println(segmentLenght);
	for (int row = 0; row < segmentLenght; row++) {
	    for (int col = 0; col < segmentWidth; col++) {
		segment[row][col] = TileTypes.GRASS;
	    }
	}

	for (int row = 0; row < segmentLenght; row++) {
	    segment[row][0] = TileTypes.TREE;
	    segment[row][segmentWidth-1] = TileTypes.TREE;
	}



	for (int row = segmentLenght-5; row < segmentLenght-3; row++) {
	    for (int col = 2; col < segmentWidth-2; col++) {
		segment[row][col] = TileTypes.WATER;
	    }
	}

	for (int row = segmentLenght-2; row < segmentLenght; row++) {
	    for (int col = 0; col < segmentWidth; col++) {
		segment[row][col] = TileTypes.ASPHALT;
	    }
	}
    }

    @Override public void generateSegment() {
	fillStartWithTiles();
    }
}

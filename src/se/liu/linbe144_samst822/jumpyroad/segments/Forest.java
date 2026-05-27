package se.liu.linbe144_samst822.jumpyroad.segments;

import se.liu.linbe144_samst822.jumpyroad.tiles.TileTypes;

import java.util.Random;

/**
 * Generates a dense forest biome blueprint.
 * Fills the segment with trees but ensures a safe grass path through the center.
 */
public class Forest extends AbstractSegment
{
    /** Procent chance a tree spawns on a tile in forest segment, else a grass tile spawns */
    public static final int TREE_SPREAD_CHANCE = 20;

    private static final int PERCENTAGE_MAX = 100;

    private static final Random RANDOM = new Random();


    public Forest() {
	super(SegmentTypes.FOREST);
	generateSegment();
    }

    @Override public void generateSegment() {
	for (int col = 0; col < segmentWidth; col++) {
	    segment[segmentLength-1][col] = TileTypes.GRASS;
	}

	for (int row = 0; row < segmentLength - 1; row++) {
	    for (int col = 0; col < segmentWidth; col++) {
		if (RANDOM.nextInt(PERCENTAGE_MAX) < TREE_SPREAD_CHANCE){
		    segment[row][col] = TileTypes.TREE;
		} else {
		    segment[row][col] = TileTypes.GRASS;
		}
	    }
	    segment[row][0] = TileTypes.TREE;
	    segment[row][segmentWidth - 1] = TileTypes.TREE;
	}
    }



}

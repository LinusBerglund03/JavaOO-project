package se.liu.linbe144_samst822.jumpyroad.segments;

import se.liu.linbe144_samst822.jumpyroad.GamePanel;
import se.liu.linbe144_samst822.jumpyroad.tiles.TileTypes;

import java.util.Random;

/**
 * Generates a dense forest biome blueprint.
 * Fills the segment with trees but ensures a safe grass path through the center.
 */
public class Forest extends AbstractSegment
{
    public static final int TREE_SPREAD_CHANCE = 20;

    private Random random = new Random();


    public Forest(GamePanel gamePanel) {
	super(SegmentTypes.FOREST);
	generateSegment();
    }

    @Override public void generateSegment() {
	for (int row = 0; row < segmentLength; row++) {
	    for (int col = 0; col < segmentWidth; col++) {
		segment[row][col] = TileTypes.GRASS;
		if (random.nextInt(100) < TREE_SPREAD_CHANCE){
		    segment[row][col] = TileTypes.TREE;
		}
	    }
	    segment[row][0] = TileTypes.TREE;
	    segment[row][segmentWidth - 1] = TileTypes.TREE;
	}
    }



}

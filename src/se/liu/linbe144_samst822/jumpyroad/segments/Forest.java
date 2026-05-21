package se.liu.linbe144_samst822.jumpyroad.segments;

import se.liu.linbe144_samst822.jumpyroad.Direction;
import se.liu.linbe144_samst822.jumpyroad.GamePanel;
import se.liu.linbe144_samst822.jumpyroad.tiles.TileTypes;

import java.util.Random;

/**
 * Generates a dense forest biome blueprint.
 * Fills the segment with trees but ensures a safe grass path through the center.
 */
public class Forest extends AbstractSegment
{
    public static final int TREE_SEED_PROCENT = 5;
    public static final int TREE_SPREAD_CHANCE = 20;

    private Random random = new Random();


    public Forest(GamePanel gamePanel) {
	super(SegmentTypes.FOREST);
	generateSegment();
    }

    @Override public void generateSegment() {
	// Fill with grass
	for (int row = 0; row < segmentLength; row++) {
	    for (int col = 0; col < segmentWidth; col++) {
		segment[row][col] = TileTypes.GRASS;
	    }
	}

	// Place some trees in random spots
	for (int row = 0; row < segmentLength; row++) {
	    for (int col = 0; col < segmentWidth; col++) {

		if(random.nextInt(100) < TREE_SEED_PROCENT){
		    placeTree(row, col);
		}
	    }
	}

	// PLace trees int the corners
	placeTree(0, 0);
	placeTree(segmentLength - 1, 0);
	placeTree(0, segmentWidth - 1);
	placeTree(segmentLength - 1, segmentWidth - 1);
    }
    
    private void placeTree(int row, int col){
	if (0 > row || row > segmentLength - 1){
	    return;
	}

	if (0 > col || col > segmentWidth - 1){
	    return;
	}
	segment[row][col] = TileTypes.TREE;
	for (Direction direction : Direction.values()){

	    if (random.nextInt(100) < TREE_SPREAD_CHANCE){
		switch (direction){
		    case UP -> placeTree(row - 1, col);
		    case DOWN -> placeTree(row + 1, col);
		    case LEFT -> placeTree(row, col - 1);
		    case RIGHT -> placeTree(row, col + 1);
		}
	    }
	}
    }
}

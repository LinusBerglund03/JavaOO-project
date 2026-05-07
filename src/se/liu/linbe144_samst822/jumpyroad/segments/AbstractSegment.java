package se.liu.linbe144_samst822.jumpyroad.segments;

import se.liu.linbe144_samst822.jumpyroad.GamePanel;
import se.liu.linbe144_samst822.jumpyroad.tiles.TileTypes;

import java.awt.*;
import java.util.Random;



/**
 * The segment is represented as a 2D list of tiletypes (a blueprint)
 */
public abstract class AbstractSegment
{
    protected SegmentTypes segmentType = null;

    private Random rnd = new Random();


    /** Minimum length (rows) a segment can be generated as (stored in SegmentTypes). */
    protected int minLength;

    /** Maximum length (rows) a segment can be generated as (stored in SegmentTypes). */
    protected int maxLength;

    /** (Randomised) Actual lenght of a segment within minLenght and maxLength. */
    protected int segmentLenght;

    protected int segmentWidth = GamePanel.MAX_SCREEN_COL;

    /** A 2D list of tile types (this is returned to SegmentGenerator). */
    protected TileTypes[][] segment = null;

    protected GamePanel gamePanel;

    protected AbstractSegment(GamePanel gamePanel, SegmentTypes segmentType) {
	this.segmentType = segmentType;

	this.gamePanel = gamePanel;

	this.minLength = segmentType.minLength;
	this.maxLength = segmentType.maxLenth;
	this.segmentLenght = rnd.nextInt(minLength, maxLength + 1);

	segment = new TileTypes[segmentLenght][segmentWidth];
    }

    public abstract void generateSegment();

    public TileTypes[][] getSegment() {
	return segment;
    }


    public void draw(Graphics g, int cameraY){

    }

    @Override public String toString() {
	StringBuilder builder = new StringBuilder();
	// Add the squares to the builder
	for (int row = 0; row < segmentLenght; row++) {
	    for (int i = 0; i < segmentWidth; i++) {
		switch (segment[row][i]){
		    case GRASS -> builder.append("G ");
		    case TREE -> builder.append("T ");
		    case WATER -> builder.append("W ");
		    case ASPHALT -> builder.append("A ");
		    case null, default -> builder.append("#");
		}
	    }
	    builder.append("\n");
	}
	return builder.toString();
    }


}

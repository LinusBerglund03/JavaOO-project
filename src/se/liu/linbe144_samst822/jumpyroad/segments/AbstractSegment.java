package se.liu.linbe144_samst822.jumpyroad.segments;

import se.liu.linbe144_samst822.jumpyroad.GamePanel;
import se.liu.linbe144_samst822.jumpyroad.tiles.TileTypes;

import java.awt.*;
import java.util.Random;

/**
 * The base blueprint class for all level segments (biomes) in the game.
 * Generates and stores a 2D array of {@link TileTypes} to represent the layout.
 * <p>
 * Segments do not store physical tiles or world coordinates; they act purely
 * as structural templates that the {@code LevelManager} uses to instantiate
 * the physical game world.
 * </p>
 */
public abstract class AbstractSegment
{

    /** The metadata definition for this segment type (e.g., Forest, Road). */
    protected SegmentTypes segmentType = null;

    /** Internal random number generator for calculating segment variety and length. */
    private Random rnd = new Random();

    /** The minimum number of rows this segment is allowed to span. */
    protected int minLength;

    /** The maximum number of rows this segment is allowed to span. */
    protected int maxLength;

    /** The actual, randomized number of rows generated for this specific instance. */
    protected int segmentLenght;

    /** The horizontal width of the segment, constrained by the screen's maximum columns. */
    protected int segmentWidth = GamePanel.MAX_SCREEN_COL;

    /** The logical layout of the segment represented as a 2D array of tile types. */
    protected TileTypes[][] segment = null;

    /** Reference to the main game panel for accessing global constants. */
    protected GamePanel gamePanel;

    /**
     * Initializes the segment's constraints and randomizes its length.
     * * @param gamePanel   The main game panel.
     * @param segmentType The type of segment to create.
     */
    protected AbstractSegment(GamePanel gamePanel, SegmentTypes segmentType) {
	this.segmentType = segmentType;

	this.gamePanel = gamePanel;

	this.minLength = segmentType.minLength;
	this.maxLength = segmentType.maxLenth;
	this.segmentLenght = rnd.nextInt(minLength, maxLength + 1);

	segment = new TileTypes[segmentLenght][segmentWidth];
    }

    /**
     * Populates the 2D {@code segment} array with specific {@code TileTypes}.
     * Must be implemented by subclasses to define unique geography and obstacle placement.
     */
    public abstract void generateSegment();

    /**
     * Returns the generated blueprint array.
     * * @return A 2D array of TileTypes.
     */
    public TileTypes[][] getSegment() {
	return segment;
    }

    /**
     * Returns a string representation of the segment's grid for debugging.
     * * @return A string containing characters representing the tile types.
     */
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

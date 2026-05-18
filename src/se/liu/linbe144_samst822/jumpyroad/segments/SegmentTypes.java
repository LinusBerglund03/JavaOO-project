package se.liu.linbe144_samst822.jumpyroad.segments;

import se.liu.linbe144_samst822.jumpyroad.GamePanel;

/**
 * Enumerates the available biomes or map sections that can be generated.
 * Defines the structural constraints for each biome type, specifically
 * the minimum and maximum number of rows it can span.
 */
public enum SegmentTypes
{
    /** The initial starting area. */
    START(GamePanel.MAX_SCREEN_ROW + 2, GamePanel.MAX_SCREEN_ROW + 2),

    /** A forest biome with trees. */
    FOREST(3, 7),

    /** A water-filled biome. */
    RIVER(3, 7),

    /** A road biome for vehicle hazards. */
    ROAD(5, 5);

    /** The minimum number of rows required for this specific biome. */
    private final int minLength;

    /** The maximum number of rows this biome can occupy. */
    private final int maxLength;

    /**
     * Initializes the segment type with length constraints.
     * * @param minLength Minimum row count.
     * @param maxLenth  Maximum row count.
     */
    SegmentTypes(final int minLength, final int maxLenth) {
	this.minLength = minLength;
	this.maxLength = maxLenth;
    }

    /** @return The minimum row count. */
    public int getMinLength() { return minLength; }

    /** @return The maximum row count. */
    public int getMaxLength() { return maxLength; }
}
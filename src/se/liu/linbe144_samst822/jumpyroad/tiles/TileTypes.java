package se.liu.linbe144_samst822.jumpyroad.tiles;

/**
 * Represents the distinct categories of terrain or environmental blocks available in the game world.
 * <p>
 * These enumerations are used primarily as lightweight blueprints by the {@code LevelManager}
 * and {@code SegmentGenerator} to proceduraly design row layouts before instantiating
 * the actual, memory-heavy physical tile objects.
 * </p>
 */
public enum TileTypes
{
    /** Represents a safe, walkable grassy area. */
    GRASS(false),

    /** Represents a solid obstacle (tree) on grass that blocks player movement. */
    TREE(true),

    /** Represents a water hazard that require floating platforms or lillypads to cross. */
    WATER(false),

    /** Represents a road surface where fast-moving vehicle hazards spawn. */
    ASPHALT(false);

    /**
     * Determines the physical solidity of the tile type.
     * If {@code true}, the {@code LevelManager} will treat this tile as an impassable obstacle.
     */
    private final boolean collision;

    TileTypes(final boolean collision) {
        this.collision = collision;
    }

    public boolean isCollision() {
        return collision;
    }
}

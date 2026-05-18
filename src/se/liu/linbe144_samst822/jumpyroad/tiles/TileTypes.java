package se.liu.linbe144_samst822.jumpyroad.tiles;

public enum TileTypes
{
    /**
     * Enumerates the various types of environment biomes or segment building blocks
     * available in the game. Used strictly as lightweight blueprints for map generation
     * before the {@code LevelManager} instantiates physical tiles.
     * <p>
     * Each type dictates whether the resulting physical tile will act as a solid
     * obstacle (collision = true) or a walkable path (collision = false).
     * </p>
     */


    /** Represents a safe, walkable grassy area. */
    GRASS(false),

    /** Represents a solid obstacle (tree) on grass that blocks player movement. */
    TREE(true),

    /** Represents a water hazard that require floating platforms or lillypads to cross. */
    WATER(false),

    /** Represents a road surface where fast-moving vehicle hazards spawn. */
    ASPHALT(false);

    /** * Determines the physical solidity of the tile type.
     * If {@code true}, the {@code LevelManager} will treat this tile as an impassable obstacle.
     */
    final boolean collision;

    TileTypes(final boolean collision) {
        this.collision = collision;
    }

    public boolean isCollision() {
        return collision;
    }
}

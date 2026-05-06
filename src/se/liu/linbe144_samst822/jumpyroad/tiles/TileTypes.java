package se.liu.linbe144_samst822.jumpyroad.tiles;

public enum TileTypes
{
    /**
     * Enumerates the various types of environment biomes or segments
     * available in the game. Used primarily for map generation and logic mapping.
     */



    /** Represents a safe, walkable grassy area. */
    GRASS(false),

    /** Represents a non walkable grass tile with a tree. */
    TREE(true),

    /** Represents a water hazard that require floating platforms or lillypads to cross. */
    WATER(true),

    /** Represents a road surface where vehicles (hazards) typically travel. */
    ASPHALT(false);

    final boolean collision;

    TileTypes(final boolean collision) {
        this.collision = collision;
    }

    public boolean isCollision() {
        return collision;
    }
}

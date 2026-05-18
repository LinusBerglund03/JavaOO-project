package se.liu.linbe144_samst822.jumpyroad.entities;

import se.liu.linbe144_samst822.jumpyroad.Direction;

public interface Movable
{
    /**
     * Initiates movement for the entity in the specified direction.
     * The exact behavior (e.g., instant teleportation vs. smooth sliding)
     * depends on the specific implementation of the entity.
     *
     * @param dir The direction the entity should attempt to move.
     */
    public void move(Direction dir);
}

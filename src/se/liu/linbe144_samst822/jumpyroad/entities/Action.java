package se.liu.linbe144_samst822.jumpyroad.entities;

/**
 * Defines the distinct animation and behavioral states applicable to dynamic entities.
 * <p>
 * Used primarily by the rendering and physics engine to determine which sprite
 * animation sequence to play and how to regulate movement logic during a specific frame.
 * </p>
 */
public enum Action
{
    /**
     * Represents a stationary state where the entity is resting on a grid tile.
     * Typically triggers a looping breathing or standing animation sequence.
     */
    IDLE,

    /**
     * Represents a continuous movement state.
     * Triggers a looping walking or jumping animation sequence.
     */
    MOVE
}

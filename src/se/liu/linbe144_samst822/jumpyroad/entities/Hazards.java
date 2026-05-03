package se.liu.linbe144_samst822.jumpyroad.entities;

import se.liu.linbe144_samst822.jumpyroad.Direction;

import java.awt.*;

public class Hazards extends AbstractEntity
{

    /**
     * Represents dangerous obstacles in the game, such as trucks and cars.
     * Hazards typically move automatically across the screen horizontally
     * and cause the player to lose upon collision.
     */

    protected Hazards(final int x, final int y, final int width, final int height, final int speed) {
        super(x, y, width, height, speed);
    }

    /**
     * {@inheritDoc}
     * <p>
     * For Hazards, this handles automatic horizontal movement across the screen
     * and updates the position of its collision hitbox.
     * </p>
     */
    @Override public void update() {

    }

    /**
     * {@inheritDoc}
     * <p>
     * Renders the specific vehicle sprite based on its movement direction.
     * </p>
     *
     * @param g {@inheritDoc}
     */
    @Override public void draw(final Graphics g) {

    }

}

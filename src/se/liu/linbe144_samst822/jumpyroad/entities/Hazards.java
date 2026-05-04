package se.liu.linbe144_samst822.jumpyroad.entities;

import se.liu.linbe144_samst822.jumpyroad.GamePanel;

public class Hazards extends AbstractEntity
{

    /**
     * Represents dangerous obstacles in the game, such as trucks and cars.
     * Hazards typically move automatically across the screen horizontally
     * and cause the player to lose upon collision.
     */

    protected Hazards(GamePanel gamePanel, final int x, final int y, final int width, final int height, final int speed) {
        super(gamePanel, x, y, width, height, speed);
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
}

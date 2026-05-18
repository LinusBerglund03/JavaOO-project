package se.liu.linbe144_samst822.jumpyroad.entities;

import se.liu.linbe144_samst822.jumpyroad.Direction;
import se.liu.linbe144_samst822.jumpyroad.GamePanel;

import java.awt.*;


/**
 * Represents dangerous obstacles in the game, such as trucks and cars.
 * Hazards are dynamic entities that typically autonomously across the
 * screen horizontally and trigger a game-over state upon collision with the player.
 */
public abstract class AbstractHazard extends AbstractEntity
{

    private boolean collision;

    protected AbstractHazard(GamePanel gamePanel, final int x, final int y, final int width,
                             final int height, final int speed, final boolean collision, Direction direction) {
        super(gamePanel, x, y, width, height, speed, new Rectangle(x, y, width, height), direction);
        this.collision = collision;
    }

    /**
     * {@inheritDoc}
     * <p>
     * For Hazards, this handles automatic horizontal movement across the screen
     * and continuously updates the position of its collision hitbox.
     * </p>
     */
    @Override public void update() {
        switch (direction){
            case LEFT 	-> x -= speed;
            case RIGHT 	-> x += speed;
            case null, default -> speed = 0;
	}

        //this.worldY += gamePanel.getCameraSpeed();
        hitbox.x = x;
        hitbox.y = worldY;
    }

    @Override public void draw(final Graphics g, final int cameraY) {
        Graphics2D g2 = (Graphics2D) g;
        screenY = worldY + cameraY;

        g2.fillRect(x, screenY, width, height);
    }

    public boolean isCollision() {
        return collision;
    }


}

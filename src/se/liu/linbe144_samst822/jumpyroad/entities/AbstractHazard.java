package se.liu.linbe144_samst822.jumpyroad.entities;

import se.liu.linbe144_samst822.jumpyroad.GamePanel;

import java.awt.*;

public abstract class AbstractHazard extends AbstractEntity
{

    private boolean collision;

    /**
     * Represents dangerous obstacles in the game, such as trucks and cars.
     * Hazards are dynamic entities that typically move autonomously across the
     * screen horizontally and trigger a game-over state upon collision with the player.
     */

    protected AbstractHazard(GamePanel gamePanel, final int x, final int y, final int width, final int height, final int speed, final boolean collision) {
        super(gamePanel, x, y, width, height, speed);
        this.collision = collision;
        this.hitbox = new Rectangle(x, y, width, height);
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
            case null, default -> System.out.println("Error: AbstractHazard.update.switch");
	}

        this.worldY += gamePanel.getCameraSpeed();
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

    @Override protected void loadEntitySprites() {
        return;
    }


}

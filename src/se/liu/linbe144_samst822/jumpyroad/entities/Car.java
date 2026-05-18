package se.liu.linbe144_samst822.jumpyroad.entities;

import se.liu.linbe144_samst822.jumpyroad.Direction;
import se.liu.linbe144_samst822.jumpyroad.GamePanel;

import java.awt.*;

public class Car extends AbstractHazard
{
    /**
     * Represents dangerous obstacles in the game, such as trucks and cars. Hazards are dynamic entities that typically move autonomously across
     * the screen horizontally and trigger a game-over state upon collision with the player.
     *
     * @param gamePanel
     * @param x
     * @param y
     * @param width
     * @param height
     * @param speed
     * @param collision
     */
    protected Car(final GamePanel gamePanel, final int x, final int y, final int width,
		  final int height, final int speed, final boolean collision, Direction direction)
    {
	super(gamePanel, x, y, width, height, speed, collision, direction);
    }

    protected void loadEntitySprites() {
	// Empty for now
    }

    @Override public void draw(final Graphics g, final int cameraY) {
	Graphics2D g2 = (Graphics2D) g;


	screenY = worldY + cameraY;
	g2.setColor(Color.RED);
	g2.fillRect(x, screenY, width, height);
    }
}

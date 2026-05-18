package se.liu.linbe144_samst822.jumpyroad.entities;

import se.liu.linbe144_samst822.jumpyroad.Direction;
import se.liu.linbe144_samst822.jumpyroad.GamePanel;

import java.awt.*;
/**
 * Represents a car within the game.
 * <p>
 * Cars are autonomous hazards that spawn on asphalt tiles, move horizontally
 * at a fixed speed, and trigger a game-over state if they collide with the player.
 * </p>
 */

public class Car extends AbstractHazard
{
    /**
     * Constructs a new Car instance with specified spatial attributes, movement speed,
     * and initial horizontal orientation.
     *
     * @param gamePanel The central game panel engine used for global state and layout metrics.
     * @param x         The initial absolute X-coordinate in pixels.
     * @param y         The initial absolute world Y-coordinate in pixels.
     * @param width     The width of the car's bounding area in pixels.
     * @param height    The height of the car's bounding area in pixels.
     * @param speed     The constant velocity of the car in pixels per frame.
     * @param collision Indicates if this hazard possesses active collision boundaries.
     * @param dir       The horizontal direction (LEFT or RIGHT) the car drives toward.
     */
    protected Car(final GamePanel gamePanel, final int x, final int y, final int width,
		  final int height, final int speed, final boolean collision, Direction direction)
    {
	super(gamePanel, x, y, width, height, speed, collision, direction);
    }

    /**
     * Renders the car onto the screen.
     * Draws a solid colored bounding box representing the vehicle at its current world coordinates.
     *
     * @param g        The Graphics context used for drawing.
     * @param cameraY  The current vertical scroll offset of the camera view.
     */
    @Override public void draw(final Graphics g, final int cameraY) {
	Graphics2D g2 = (Graphics2D) g;

	screenY = worldY + cameraY;
	g2.setColor(Color.RED);
	g2.fillRect(x, screenY, width, height);
    }
}

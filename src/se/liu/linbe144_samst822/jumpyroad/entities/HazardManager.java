package se.liu.linbe144_samst822.jumpyroad.entities;

import se.liu.linbe144_samst822.jumpyroad.Direction;
import se.liu.linbe144_samst822.jumpyroad.GameLogger;
import se.liu.linbe144_samst822.jumpyroad.GamePanel;

import java.awt.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Orchestrates the lifecycle, physics updates, boundary checking, and rendering
 * of all active dynamic hazards (e.g., cars, obstacles) currently present in the world.
 */
public class HazardManager
{
    /** Collection tracking all currently active hazards in the game world. */
    private List<AbstractHazard> hazards = new ArrayList<>();

    /** Cached reference to the primary game panel configuration. */
    private GamePanel gamePanel;

    /**
     * Initializes the HazardManager with a link to the central game engine.
     *
     * @param gamePanel The active GamePanel instance.
     */
    public HazardManager(final GamePanel gamePanel) {
	this.gamePanel = gamePanel;
    }

    /**
     * Updates the position and directional state of all registered hazards.
     * Automatically handles the removal of hazards that have scrolled below the viewport
     * and safely handles reversing or adjusting out-of-bounds entities.
     */
    public void update(){
	Iterator<AbstractHazard> iterator = hazards.iterator();

	while (iterator.hasNext()){
	    AbstractHazard hazard = iterator.next();
	    hazard.update();

	    if(isBelowScreen(hazard)){
		iterator.remove();
		GameLogger.LOGGER.info("Removed a car below the screen.");
	    }

	    if(isOutsideScreen(hazard)){
		// Hazard turns back
		Direction newDirection = Direction.LEFT;
		if(hazard.direction == Direction.LEFT){
		    newDirection = Direction.RIGHT;
		}
		hazard.setDirection(newDirection);
	    }
	}
    }

    /**
     * Iterates through all tracked hazards and invokes their rendering pipelines.
     *
     * @param g       The Graphics context used to draw the entities.
     * @param cameraY The current vertical scrolling position of the camera.
     */
    public void draw(final Graphics g, final int cameraY){
	for (AbstractHazard hazard : hazards){
	    hazard.draw(g, cameraY);
	}
    }

    /**
     * Evaluates whether a hazard has traveled completely beyond the horizontal bounds
     * of the visible game screen.
     *
     * @param hazard The specific hazard entity to evaluate.
     * @return true if the hazard is completely outside the horizontal screen limits.
     */
    private boolean isOutsideScreen(AbstractHazard hazard){
	int screenWidth = gamePanel.getWidth();
	int tileSize = gamePanel.getTileSize();

	// Outside left or right -- later change so when hazard drove oputside it just changes its x value
	if (-tileSize*2 > hazard.getX() || hazard.getX() > screenWidth + tileSize*2){
	    return true;
	}
	return false;
    }

    /**
     * Evaluates whether a hazard has been passed by the camera's upward progression,
     * placing it safely below the screen's bottom kill-zone boundary.
     *
     * @param hazard The specific hazard entity to evaluate.
     * @return true if the hazard is completely below the visible game screen area.
     */
    private boolean isBelowScreen(AbstractHazard hazard){
	int screenHeight = gamePanel.getHeight();
	int tileSize = gamePanel.getTileSize();

	// Scrolled passed hazard entity
	int hazardScreenY = hazard.worldCoordinate.y - gamePanel.getCameraOffset();
	if (hazardScreenY > screenHeight + 2*tileSize){
	    return true;
	}

	return false;
    }

    /**
     * Dynamically instantiates a new vehicle (Car) entity and appends it to the active
     * tracking list.
     *
     * @param x       The initial absolute X-coordinate.
     * @param worldY  The absolute world Y-coordinate representing the targeted road row.
     * @param speed   The movement velocity of the spawned vehicle.
     * @param dir     The structural direction vector for the vehicle's traversal.
     */
    public void spawnCar(int x, int worldY, int speed, Direction dir){
	int tileSize = gamePanel.getTileSize();
	Car car = new Car(gamePanel, x, worldY + (tileSize / 8), (int) (tileSize * 0.75), tileSize / 2, speed, dir);

	hazards.add(car);

	GameLogger.LOGGER.info("Spawned a car at worldY: " + worldY + " with direction: " + dir);
    }

    /**
     * Provides access to the underlying list of active hazards.
     * Used primarily for global collision evaluation routines.
     *
     * @return A list containing all instantiated, active hazards.
     */
    public List<AbstractHazard> getHazards() {
	return hazards;
    }
}

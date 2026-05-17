package se.liu.linbe144_samst822.jumpyroad.entities;

import se.liu.linbe144_samst822.jumpyroad.Direction;
import se.liu.linbe144_samst822.jumpyroad.GamePanel;

import java.awt.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class HazardManager
{
    private List<AbstractHazard> hazards = new ArrayList<>();

    private GamePanel gamePanel;

    public HazardManager(final GamePanel gamePanel) {
	this.gamePanel = gamePanel;
    }

    public void update(){
	Iterator<AbstractHazard> iterator = hazards.iterator();

	while (iterator.hasNext()){
	    AbstractHazard hazard = iterator.next();
	    hazard.update();

	    if(isBelowScreen(hazard)){
		iterator.remove();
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

    public void draw(final Graphics g, final int cameraY){
	for (AbstractHazard hazard : hazards){
	    hazard.draw(g, cameraY);
	}
    }

    /** returns true if hazard is outside screen horizontally */
    private boolean isOutsideScreen(AbstractHazard hazard){
	int screenWidth = gamePanel.getWidth();
	int tileSize = gamePanel.getTileSize();

	// Outside left or right -- later change so when hazard drove oputside it just changes its x value
	if (-tileSize*2 > hazard.getX() || hazard.getX() > screenWidth + tileSize*2){
	    return true;
	}
	return false;
    }

    private boolean isBelowScreen(AbstractHazard hazard){
	int screenHeight = gamePanel.getHeight();
	int tileSize = gamePanel.getTileSize();

	// Scrolled passed hazard entity
	int hazardScreenY = hazard.worldY - gamePanel.getCameraOffset();
	if (hazardScreenY > screenHeight + 2*tileSize){
	    return true;
	}

	return false;
    }

    public void spawnCar(int x, int worldY, int speed, Direction dir){
	int tileSize = gamePanel.getTileSize();
	Car car = new Car(gamePanel, x, worldY + (tileSize / 8), (int) (tileSize * 0.75), tileSize / 2, speed, true, dir);

	hazards.add(car);
    }

    public List<AbstractHazard> getHazards() {
	return hazards;
    }
}

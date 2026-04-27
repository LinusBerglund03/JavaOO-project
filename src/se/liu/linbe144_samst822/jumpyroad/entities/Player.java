package se.liu.linbe144_samst822.jumpyroad.entities;

import se.liu.linbe144_samst822.jumpyroad.Direction;
import se.liu.linbe144_samst822.jumpyroad.GamePanel;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Player extends AbstractEntity
{
    /*
    Should be able to move in all directions
     */
    private BufferedImage currentImage;
    private boolean isJumping = false;
    private int targetX, targetY;
    private int spriteCounter = 0;



    private int tileScale = GamePanel.getTileSize();

    public Player(final int x, final int y, final int width, final int height, final int speed) {
	super(x, y, width, height, speed);

	this.direction = Direction.RIGHT;
	this.hitbox = new Rectangle(x, y, tileScale, tileScale); // temporary untill hitbox handling is implemented

	getPlayerImage();
    }

    public void getPlayerImage() {

	try {

	    up1 = ImageIO.read(getClass().getResourceAsStream("/images/duckee/yellow/packed_animations/png_sequence/duckee_animations1.png"));
	    up2 = ImageIO.read(getClass().getResourceAsStream("/images/duckee/yellow/packed_animations/png_sequence/duckee_animations1.png"));
	    down1 = ImageIO.read(getClass().getResourceAsStream("/images/duckee/yellow/packed_animations/png_sequence/duckee_animations1.png"));
	    down2 = ImageIO.read(getClass().getResourceAsStream("/images/duckee/yellow/packed_animations/png_sequence/duckee_animations1.png"));
	    right1 = ImageIO.read(getClass().getResourceAsStream("/images/duckee/yellow/packed_animations/png_sequence/duckee_animations1.png"));
	    right2 = ImageIO.read(getClass().getResourceAsStream("/images/duckee/yellow/packed_animations/png_sequence/duckee_animations1.png"));
	    left1 = ImageIO.read(getClass().getResourceAsStream("/images/duckee/yellow/packed_animations/png_sequence/duckee_animations1.png"));
	    left2 = ImageIO.read(getClass().getResourceAsStream("/images/duckee/yellow/packed_animations/png_sequence/duckee_animations1.png"));


	} catch(IOException e) {
	    e.printStackTrace();
	}
    }

    public void draw(Graphics g) {
	// g.fillRect(x, y, tileScale, tileScale);
	Graphics2D g2 = (Graphics2D) g;
	switch(direction){
	    case UP:
		currentImage = up1;
		break;
	    case DOWN:
		currentImage = down1;
		break;
	    case RIGHT:
		currentImage = right1;
		break;
	    case LEFT:
		currentImage = left1;
		break;
	}

	g2.drawImage(currentImage, x, y, tileScale, tileScale, null);
    }

    @Override public void update() {
	// Movement animation
	if (isJumping){
	    System.out.println("Jump: ");
	    if (Math.abs(y - targetY) <= speed && Math.abs(x - targetX) <= speed){
		System.out.println("yes");
		y = targetY;
		x = targetX;
		isJumping = false;
	    }
	    if (y > targetY) { y -= speed; } // Up
	    if (y < targetY) { y += speed; } // Down
	    if (x > targetX) { x -= speed; } // Left
	    if (x < targetX) { x += speed; } // Right




	    System.out.println(x + " " + targetX + "\n" + y + " " + targetY);

	}

	hitbox.x = this.x;
	hitbox.y = this.y;

	if (!isJumping && ((x % tileScale != 0) || (y % tileScale != 0))){
	    System.out.println("Bugg");
	    System.out.println("tileScale = " + tileScale);
	    System.out.println("isJumping = " + isJumping);
	    System.out.println("x = " + x);
	    System.out.println("targetX = " + targetX);
	    System.out.println("y = " + y);
	    System.out.println("targetY = " + targetY);
	    System.out.println("speed = " + speed);
	    System.exit(1);
	}
    }

    @Override public void move(final Direction dir) {
	// Initiate movment and start the jump to that tile,
	// calls update to smoothly move it there
	if (isJumping) {return;}
	isJumping = true;
	this.direction = dir;
	switch (dir){
	    case LEFT:
		targetX = x - tileScale;
		targetY = y;
		break;
	    case RIGHT:
		targetX = x + tileScale;
		targetY = y;
		break;
	    case UP:
		targetY = y - tileScale;
		targetX = x;
		break;
	    case DOWN:
		targetY = y + tileScale;
		targetX = x;
		break;
	}
	System.out.println(dir + " " + x + " " + targetX + "\n" + y + " " + targetY);
    }
}

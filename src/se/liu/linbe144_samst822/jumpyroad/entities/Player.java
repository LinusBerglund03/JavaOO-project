package se.liu.linbe144_samst822.jumpyroad.entities;

import se.liu.linbe144_samst822.jumpyroad.Direction;
import se.liu.linbe144_samst822.jumpyroad.GamePanel;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Player extends AbstractEntity
{
    /*
    Should be able to move in all directions
     */
    private BufferedImage idleDuck;
    private boolean isJumping = false;
    private int targetX, targetY;
    private int spriteCounter = 0;
    private Direction direction;
    private boolean facingRight = true;

    private int tileScale = GamePanel.getTileSize();

    public Player(final int x, final int y, final int width, final int height, final int speed) {
	super(x, y, width, height, speed);
	this.hitbox = new Rectangle(x, y, tileScale, tileScale); // temporary untill hitbox handling is implemented

	getPlayerImage();
    }

    public void getPlayerImage() {

	try {

	    idleDuck = ImageIO.read(getClass().getResourceAsStream("/images/duckee/yellow/packed_animations/png_sequence/duckee_animations1.png"));

	} catch(IOException e) {
	    e.printStackTrace();
	}
    }

    public void draw(Graphics g) {
	// g.fillRect(x, y, tileScale, tileScale);
	Graphics2D g2 = (Graphics2D) g;

	AffineTransform oldTransform = g2.getTransform();

	if(!facingRight) {
	    g2.translate(x + (tileScale / 2), y + (tileScale / 2));
	    g2.scale(-1, 1);
	    g2.drawImage(idleDuck, -tileScale / 2, -tileScale / 2, tileScale, tileScale, null);
	}
	else {
	    g2.drawImage(idleDuck, x, y, tileScale, tileScale, null);
	}

	g2.setTransform(oldTransform);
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
		facingRight = false;
		targetX = x - tileScale;
		targetY = y;
		break;
	    case RIGHT:
		facingRight = true;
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

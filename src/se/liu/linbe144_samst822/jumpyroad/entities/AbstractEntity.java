package se.liu.linbe144_samst822.jumpyroad.entities;

import se.liu.linbe144_samst822.jumpyroad.Direction;

import java.awt.*;

public abstract class AbstractEntity implements Movable
{
    protected int x, y, width, height, speed;
    protected Direction direction; // To be used later for player direction when drawing
    protected Rectangle hitbox;

    protected AbstractEntity(final int x, final int y, final int width, final int height, final int speed) {
	this.x = x;
	this.y = y;
	this.width = width;
	this.height = height;
	this.speed = speed;
    }

    public abstract void update();

    public abstract void draw(Graphics g);

    public abstract void move(Direction dir);

    public int getX() {
	return x;
    }

    public int getY() {
	return y;
    }
}

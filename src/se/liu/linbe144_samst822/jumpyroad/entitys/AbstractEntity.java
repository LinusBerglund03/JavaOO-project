package se.liu.linbe144_samst822.jumpyroad.entitys;

import se.liu.linbe144_samst822.jumpyroad.Direction;

import java.awt.*;

public abstract class AbstractEntity
{
    private int x;
    private int y;
    private int width;
    private int height;
    private int speed;
    private Direction direction;
    private Rectangle hitbox;



    public int getX() {
	return x;
    }

    public int getY() {
	return y;
    }

}

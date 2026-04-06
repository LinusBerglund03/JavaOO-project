package se.liu.linbe144_samst822.jumpyroad.entities;

import se.liu.linbe144_samst822.jumpyroad.Direction;

import java.awt.*;

public class Hazards extends AbstractEntity
{

    /*
    Dangers like the trucks and cars
    Can only move from side to side
     */

    protected Hazards(final int x, final int y, final int width, final int height, final int speed) {
        super(x, y, width, height, speed);
    }

    @Override public void update() {

    }

    @Override public void draw(final Graphics g) {

    }

    @Override public void move(final Direction dir) {

    }
}

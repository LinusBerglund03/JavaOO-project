package se.liu.linbe144_samst822.jumpyroad.tiles;

import java.awt.*;

public interface Tile
{
    int getX();
    int getY();

    void draw(Graphics g);
    void getTileImage();
}

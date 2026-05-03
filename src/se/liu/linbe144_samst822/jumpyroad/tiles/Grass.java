package se.liu.linbe144_samst822.jumpyroad.tiles;

import se.liu.linbe144_samst822.jumpyroad.GamePanel;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Grass extends AbstractTile
{
    private BufferedImage grassImage1 = null;

    public Grass(final GamePanel gamePanel, final boolean collision, final int x, final int y) {
        super(gamePanel, collision, x, y);
        getTileImage();
    }

    @Override public void draw(final Graphics g) {
        Graphics2D g2 = (Graphics2D) g;

        g2.drawImage(grassImage1, x, y, tileScale, tileScale, null);
    }

    @Override public void getTileImage() {
        try {

            grassImage1 = ImageIO.read(getClass().getResourceAsStream("/images/tiles/Grass_V2.png"));

        } catch(IOException e) {
            e.printStackTrace();
        }
    }
}

package se.liu.linbe144_samst822.jumpyroad;

import javax.swing.JPanel;
import java.awt.*;

public class GamePanel extends JPanel
{
    // SCREEN SETTINGS
    public static final int ORIGINAL_TILE_SIZE = 16; // 16x16 tile
    public static final int SCALE = 4;

    public static final int TILE_SIZE = ORIGINAL_TILE_SIZE * SCALE; // 64x64 tiles
    public static final int MAX_SCREEN_COL = 7;
    public static final int MAX_SCREEN_ROW = 12;
    public static final int SCREEN_WIDTH = TILE_SIZE * MAX_SCREEN_COL; // 448 pixels
    public static final int SCREEN_HEIGHT = TILE_SIZE * MAX_SCREEN_ROW; // 768 pixels

    public GamePanel() {
	this.setPreferredSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT));
	this.setBackground(Color.GREEN);
	this.setDoubleBuffered(true); // To increse preformance
    }

    @Override protected void paintComponent(final Graphics g) {
	super.paintComponent(g);
	Graphics2D g2D = (Graphics2D) g;
    }

}

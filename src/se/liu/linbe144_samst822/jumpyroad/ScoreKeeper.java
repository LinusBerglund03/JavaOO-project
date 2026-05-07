package se.liu.linbe144_samst822.jumpyroad;

import se.liu.linbe144_samst822.jumpyroad.entities.Player;

import java.awt.*;

/**
 * Monitors the player's progress and manages the scoring logic.
 * The score is derived from the furthest absolute row reached by the player.
 */
public class ScoreKeeper
{
    // TEXT SETTINGS
    private static final Color TEXT_COLOR = Color.BLACK;
    private static final int TEXT_SIZE = 30;
    private static final String TEXT_FONT_NAME = "Cooper Black";
    private static final Font TEXT_FONT = new Font(TEXT_FONT_NAME, Font.BOLD, TEXT_SIZE);


    private GamePanel gamePanel;
    private Player player;

    /** The current calculated score. */
    private int score = 0;

    public ScoreKeeper(final GamePanel gamePanel, final Player player) {
	this.gamePanel = gamePanel;
	this.player = player;

	final int tileSize = gamePanel.getTileSize();
	score = player.getWorldY() / tileSize;
    }

    /**
     * Calculates the player's current score based on their highest reached world-Y coordinate.
     */
    public void update(){
	score = player.getHighestRow();
    }

    /**
     * Draws the score counter at the top of the screen.
     * @param g The graphics context.
     */
    public void draw(Graphics g){
	Graphics2D g2 = (Graphics2D) g;

	g.setFont(TEXT_FONT); // Optional: set font
	g.setColor(TEXT_COLOR); // Optional: set color

	g2.drawString(Integer.toString(score), (GamePanel.MAX_SCREEN_COL / 2 * gamePanel.getTileSize()), TEXT_SIZE * 2);
    }
}

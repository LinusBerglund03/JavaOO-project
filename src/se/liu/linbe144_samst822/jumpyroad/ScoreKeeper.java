package se.liu.linbe144_samst822.jumpyroad;

import se.liu.linbe144_samst822.jumpyroad.entities.Player;

import java.awt.*;

public class ScoreKeeper
{
    // TEXT SETTINGS
    private static final Color TEXT_COLOR = Color.BLACK;
    private static final int TEXT_SIZE = 20;
    private static final String TEXT_FONT_NAME = "Arial";
    private static final Font TEXT_FONT = new Font(TEXT_FONT_NAME, Font.BOLD, TEXT_SIZE);


    private GamePanel gamePanel;
    private Player player;

    private int score = 0;

    public ScoreKeeper(final GamePanel gamePanel, final Player player) {
	this.gamePanel = gamePanel;
	this.player = player;

	final int tileSize = gamePanel.getTileSize();
	score = player.getWorldY() / tileSize;
    }

    public void update(){
	score = player.getHighestRow();
    }

    public void draw(Graphics g){
	Graphics2D g2 = (Graphics2D) g;

	g.setFont(TEXT_FONT); // Optional: set font
	g.setColor(TEXT_COLOR); // Optional: set color

	g2.drawString(Integer.toString(score), (GamePanel.MAX_SCREEN_COL / 2 * gamePanel.getTileSize()), TEXT_SIZE * 2);

    }
}

package se.liu.linbe144_samst822.jumpyroad;

import se.liu.linbe144_samst822.jumpyroad.entities.Player;

import java.awt.*;

/**
 * Monitors the player's progress and manages the scoring logic.
 * The score is derived from the furthest absolute row reached by the player.
 */
public class ScoreKeeper
{
    /** The referense screen {@code tileSize} used when delveloping */
    private static final int REFERENCE_SCREEN_TILE_SIZE = 96;

    // TEXT SETTINGS
    private static final Color TEXT_COLOR = Color.BLACK;
    private static final int SCORE_TEXT_SIZE = 30;
    private static final String TEXT_FONT_NAME = "Cooper Black";

    private GamePanel gamePanel;
    private Player player;

    private int tileSize;
    private int gameOverTextSize = 0;
    private int gameOverY;

    private Font textFont;

    /** The current calculated score. */
    private int score = 0;
    private int currentRow = 0;
    private int startingRow;

    public ScoreKeeper(final GamePanel gamePanel, final Player player) {
	this.gamePanel = gamePanel;
	this.player = player;

	tileSize = gamePanel.getTileSize();
	gameOverTextSize = tileSize;
	gameOverY = tileSize * GamePanel.MAX_SCREEN_ROW / 2;
	startingRow = player.getStartingY() / tileSize;
	currentRow = player.getWorldY() / tileSize - startingRow;
	final float textScaling = (float) tileSize / 96;
	textFont = new Font(TEXT_FONT_NAME, Font.BOLD, (int) (SCORE_TEXT_SIZE * textScaling));
    }

    /**
     * Calculates the player's current score based on their {@code curretRow} and {@code startingRow}.
     * <p>
     * The score is essentially the highest reached row.
     */
    public void update(){
	if(player.getIsJumping()){return;} // Only process when player is standing still

	currentRow = Math.abs(player.getWorldY() / tileSize - startingRow);
	if (currentRow > score){
	    score = currentRow;
	}
    }

    /**
     * Draws the score counter at the top of the screen.
     * @param g The graphics context.
     */
    public void draw(Graphics g){
	Graphics2D g2 = (Graphics2D) g;

	g.setFont(textFont);
	g.setColor(TEXT_COLOR);

	int xOffset = tileSize / 2;
        g2.drawString(Integer.toString(score), GamePanel.MAX_SCREEN_COL / 2 * tileSize + xOffset, SCORE_TEXT_SIZE * 2);
	if (gamePanel.isGameOver()){
	    g2.drawString(gamePanel.getGameOverMessage(), tileSize, gameOverY - gameOverTextSize);
	    g2.drawString("Game Over", tileSize, gameOverY);
	    g2.drawString("Press ESC to exit game", tileSize, gameOverY + gameOverTextSize );
	}
    }

    public int getScore() {
	return score;
    }
}

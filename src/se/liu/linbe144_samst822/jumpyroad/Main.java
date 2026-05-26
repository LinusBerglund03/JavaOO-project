package se.liu.linbe144_samst822.jumpyroad;

import javax.swing.JFrame;
import java.awt.*;

/**
 * The entry point for the Java application.
 * Sets up the JFrame and initializes the GamePanel.
 */
public class Main
{
    /**
     * The primary entry point for the application.
     * Responsible for creating the host operating system window (JFrame)
     * and initializing the core GamePanel.
     */
    public static void main(String[] args) {
	GameLogger.setUp();
	GameLogger.LOGGER.info("Game started.");


	JFrame frame = new JFrame();
	frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	frame.setResizable(false);
	frame.setTitle("Jumpy Road");
	frame.setLayout(new BorderLayout());

	GamePanel gamePanel = new GamePanel();
	frame.add(gamePanel, BorderLayout.CENTER);

	frame.pack();

	frame.setLocationRelativeTo(null);
	frame.setVisible(true);

	gamePanel.startGameTread();
    }
}

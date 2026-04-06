package se.liu.linbe144_samst822.jumpyroad;

import javax.swing.JFrame;
import java.awt.*;

public class Main
{
    /*
    The main file where the Frame and the Thread are created
     */
    public static void main(String[] args) {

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

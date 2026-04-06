package se.liu.linbe144_samst822.jumpyroad;

import se.liu.linbe144_samst822.jumpyroad.entities.Player;

import javax.swing.*;
import java.awt.event.ActionEvent;

public class KeyHandler
{
    private Player player;

    public KeyHandler(GamePanel gamePanel, Player player) {
	this.player = player;
	setupKeyBindings(gamePanel);
    }

    private void setupKeyBindings(GamePanel gamePanel){

	final InputMap inputMap = gamePanel.getInputMap();
	final ActionMap actionMap = gamePanel.getActionMap();

	// Movement
	inputMap.put(KeyStroke.getKeyStroke("LEFT"), "moveLeft");
	inputMap.put(KeyStroke.getKeyStroke("A"), "moveLeft");
	inputMap.put(KeyStroke.getKeyStroke("RIGHT"), "moveRight");
	inputMap.put(KeyStroke.getKeyStroke("D"), "moveRight");
	inputMap.put(KeyStroke.getKeyStroke("UP"), "moveUp");
	inputMap.put(KeyStroke.getKeyStroke("W"), "moveUp");
	inputMap.put(KeyStroke.getKeyStroke("DOWN"), "moveDown");
	inputMap.put(KeyStroke.getKeyStroke("S"), "moveDown");


	actionMap.put("moveLeft", new AbstractAction()
	{
	    @Override public void actionPerformed(final ActionEvent e) {
		player.move(Direction.LEFT);
	    }
	});

	actionMap.put("moveRight", new AbstractAction()
	{
	    @Override public void actionPerformed(final ActionEvent e) {
		player.move(Direction.RIGHT);
	    }
	});

	actionMap.put("moveUp", new AbstractAction()
	{
	    @Override public void actionPerformed(final ActionEvent e) {
		player.move(Direction.UP);
	    }
	});

	actionMap.put("moveDown", new AbstractAction()
	{
	    @Override public void actionPerformed(final ActionEvent e) {
		player.move(Direction.DOWN);
	    }
	});

	// GUI
	inputMap.put(KeyStroke.getKeyStroke("ESCAPE"), "quit");

	actionMap.put("quit", new AbstractAction()
	{
	    @Override public void actionPerformed(final ActionEvent e) {
		System.exit(0);
	    }
	});
    }
}

package se.liu.linbe144_samst822.jumpyroad;

import se.liu.linbe144_samst822.jumpyroad.entities.Player;

import javax.swing.*;
import java.awt.event.ActionEvent;

/**
 * Manages all keyboard input for the game using Swing KeyBindings.
 * Binds specific keystrokes to actions, routing movement commands
 * directly to the player entity and handling system inputs like exiting.
 */
public class KeyHandler
{
    private Player player;

    public KeyHandler(GamePanel gamePanel, Player player) {
	this.player = player;
	setupKeyBindings(gamePanel);
    }

    /**
     * Configures the InputMap and ActionMap for the game panel.
     * Maps physical key presses (W, A, S, D, Arrows) to string commands,
     * and maps those strings to concrete AbstractActions.
     *
     * @param gamePanel The panel receiving the key focus.
     */
    private void setupKeyBindings(GamePanel gamePanel){

	final InputMap inputMap = gamePanel.getInputMap();
	final ActionMap actionMap = gamePanel.getActionMap();

	// Movement maps
	inputMap.put(KeyStroke.getKeyStroke("LEFT"), "moveLeft");
	inputMap.put(KeyStroke.getKeyStroke("A"), "moveLeft");
	inputMap.put(KeyStroke.getKeyStroke("RIGHT"), "moveRight");
	inputMap.put(KeyStroke.getKeyStroke("D"), "moveRight");
	inputMap.put(KeyStroke.getKeyStroke("UP"), "moveUp");
	inputMap.put(KeyStroke.getKeyStroke("W"), "moveUp");
	inputMap.put(KeyStroke.getKeyStroke("DOWN"), "moveDown");
	inputMap.put(KeyStroke.getKeyStroke("S"), "moveDown");

	// MOvement actions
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

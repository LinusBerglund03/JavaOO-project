package se.liu.linbe144_samst822.jumpyroad;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

/**
 * Global logger for Jumpyroad.
 * <p>
 * Writes to file jumpyroad.log in root file
 */
public class GameLogger
{
    /** Global logger to write loggs to text file */
    public static final Logger LOGGER = Logger.getLogger("JumpyRoadLogger");

    public static void setUp(){
	try{
	    FileHandler fileHandler = new FileHandler("jumpyroad.log", false);

	    fileHandler.setFormatter(new SimpleFormatter());

	    LOGGER.addHandler(fileHandler);

	    LOGGER.setUseParentHandlers(false);

	} catch (IOException e){
	    System.err.println("Couldnt start FileHandler for Logger to use!");
	    e.printStackTrace();
	}
    }
}

package se.liu.linbe144_samst822.jumpyroad.graphics;

import se.liu.linbe144_samst822.jumpyroad.GameLogger;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;

/**
 * Manages the loading and caching of image resources to ensure
 * each texture is only loaded into memory once per game session.
 */
public class TextureManager
{
    private final Map<String, BufferedImage> imageCache = new HashMap<>();


    /**
     * Retrieves an image from the cache, or loads it from disk if it hasn't been cached yet.
     * * @param filePath The internal resource path to the image.
     * @return The loaded BufferedImage.
     */
    public BufferedImage getImage(String filePath){
	if (imageCache.containsKey(filePath)){
	    return imageCache.get(filePath);
	}

	// Else read from disk and save it in cache using try-with-resources
	try (InputStream inputStream = getClass().getResourceAsStream(filePath)) {


	    if (inputStream == null) {
		GameLogger.LOGGER.log(Level.SEVERE, "Tile resource not found at path: " + filePath);
		throw new IllegalArgumentException("Tile resource not found at path: " + filePath);
	    }

	    BufferedImage image = ImageIO.read(inputStream);

	    if (image == null) {
		GameLogger.LOGGER.log(Level.SEVERE, "Tile resource is not a valid image format: " + filePath);
		throw new IllegalArgumentException("Tile resource is not a valid image format: " + filePath);
	    }

	    imageCache.put(filePath, image);
	    GameLogger.LOGGER.info("Added image to imageCache, file path: " + filePath);
	    return image;

	} catch(IOException e) {
	    GameLogger.LOGGER.log(Level.SEVERE, "Caught IOException when reading: " + filePath, e);
	    throw new IllegalArgumentException("Fatal error: Could not load tile image: " + filePath, e);
	}
    }
}

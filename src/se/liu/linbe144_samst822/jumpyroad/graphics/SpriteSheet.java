package se.liu.linbe144_samst822.jumpyroad.graphics;

import se.liu.linbe144_samst822.jumpyroad.GameLogger;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.logging.Level;

/**
 * Loads a master sprite sheet image from disk and provides methods
 * to extract individual frames or tiles as sub-images, with optional mirroring.
 * <p>
 * Ensures memory efficiency by allowing standard sub-images to share the internal
 * pixel array of the master sheet whenever possible.
 * </p>
 */
public class SpriteSheet
{
    /** The complete uncropped sprite sheet image loaded into memory. */
    private BufferedImage sheet;

    /** The uniform width and height of a single grid cell on the sheet in pixels. */
    private final int spriteSize;

    /**
     * Loads and validates the master sprite sheet from the resource folder.
     * Uses a fail-fast approach to immediately crash and report missing or corrupted textures.
     *
     * @param filePath   The internal resource path to the sprite sheet image (e.g., "/images/sheet.png").
     * @param spriteSize The native pixel size of each square grid frame on the sheet.
     * @throws IllegalArgumentException if the file is missing, cannot be read, or is not a valid image format.
     */
    public SpriteSheet(final String filePath, final int spriteSize) {
	this.spriteSize = spriteSize;

	try (InputStream inputStream = getClass().getResourceAsStream(filePath)) {

	    // Ensure the file actually exists before reading
	    if (inputStream == null) {
		GameLogger.LOGGER.log(Level.SEVERE, "Resource not found at path: " + filePath);
		throw new IllegalArgumentException("Resource not found at path: " + filePath);
	    }

	    this.sheet = ImageIO.read(inputStream);

	    // Ensure the file was a valid, readable image
	    if (this.sheet == null) {
		GameLogger.LOGGER.log(Level.SEVERE, "Resource is not a valid image format: " + filePath);
		throw new IllegalArgumentException("Resource is not a valid image format: " + filePath);
	    }

	} catch (IOException e) {
	    GameLogger.LOGGER.log(Level.SEVERE, "Caught IOException when reading: " + filePath, e);
	    throw new IllegalArgumentException("Fatal error: Could not load sprite sheet.", e);
	}
    }

    /**
     * Extracts a specific sub-image frame without any mirroring.
     * <p>
     * Note: This operation is highly memory-efficient as it creates a sub-image
     * reference pointing to the original master sheet's pixel buffer.
     * </p>
     *
     * @param col The zero-indexed column of the target sprite frame.
     * @param row The zero-indexed row of the target sprite frame.
     * @return A standard, unflipped BufferedImage reference to the requested frame.
     */
    public BufferedImage getSprite(int col, int row){
	int x = col * spriteSize;
	int y = row * spriteSize;

	return sheet.getSubimage(x, y, spriteSize, spriteSize);
    }

    public int getSpriteCols(){
	return sheet.getWidth() / spriteSize;
    }

    public int getSpriteRows(){
	return sheet.getHeight() / spriteSize;
    }
}

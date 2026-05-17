package se.liu.linbe144_samst822.jumpyroad.graphics;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class SpriteSheet
{
    /** The complete uncropped sprite sheet image loaded into memory. */
    private BufferedImage sheet = null;

    /** The uniform width and height of a single grid cell on the sheet in pixels. */
    private final int spriteSize;

    /**
     * Loads the master sprite sheet from the resource folder.
     * @param filePath   Resource path to the sprite sheet image.
     * @param spriteSize Native pixel size of each grid frame (e.g., 32).
     */
    public SpriteSheet(final String filePath, final int spriteSize) {
	this.spriteSize = spriteSize;

	try{
	    this.sheet = ImageIO.read(getClass().getResourceAsStream(filePath));
	} catch (IOException e) {
	    System.err.println("Failed to load sprite sheet: " + filePath);
	    e.printStackTrace();
	}
    }

    /**
     * Crops and extracts a specific sub-image from the loaded sheet using grid coordinates.
     * <p>
     * Note: Sub-images share the same internal pixel array as the master sheet,
     * making this operation highly memory efficient.
     * </p>
     * @param col The zero-indexed column of the target sprite.
     * @param row The zero-indexed row of the target sprite.
     * @return A BufferedImage reference to the specific frame.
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

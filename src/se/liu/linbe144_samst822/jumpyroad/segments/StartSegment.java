package se.liu.linbe144_samst822.jumpyroad.segments;

import se.liu.linbe144_samst822.jumpyroad.GamePanel;
import se.liu.linbe144_samst822.jumpyroad.tiles.TileTypes;

public class StartSegment extends AbstractSegment
{
    public StartSegment(final GamePanel gamePanel) {
	super(gamePanel, SegmentTypes.START);
	this.segment = generateSegment();
    }

    private void fillStartWithTiles(){
	System.out.println(segmentLenght);
	for (int row = 0; row < segmentLenght; row++) {
	    for (int col = 0; col < segmentWidth; col++) {
		segment[row][col] = TileTypes.GRASS;
	    }
	}
    }

    @Override public TileTypes[][] generateSegment() {
	fillStartWithTiles();
	return segment;
    }

}

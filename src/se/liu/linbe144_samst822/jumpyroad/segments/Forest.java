package se.liu.linbe144_samst822.jumpyroad.segments;

import se.liu.linbe144_samst822.jumpyroad.GamePanel;
import se.liu.linbe144_samst822.jumpyroad.tiles.TileTypes;

public class Forest extends AbstractSegment
{

    public Forest(GamePanel gamePanel) {
	super(gamePanel, SegmentTypes.FOREST);
    }

    @Override public TileTypes[][] generateSegment() {
	return null;
    }
}

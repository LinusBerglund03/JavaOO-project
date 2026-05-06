package se.liu.linbe144_samst822.jumpyroad.segments;

import se.liu.linbe144_samst822.jumpyroad.GamePanel;

public enum SegmentTypes
{
    /**
     *
     *
     */

    START(GamePanel.MAX_SCREEN_ROW, GamePanel.MAX_SCREEN_ROW),

    FOREST(GamePanel.MAX_SCREEN_ROW, GamePanel.MAX_SCREEN_ROW),

    RIVER(3, 7),

    ROAD(5, 5);

    final int minLength, maxLenth;

    SegmentTypes(final int minLength, final int maxLenth) {
	this.minLength = minLength;
	this.maxLenth = maxLenth;
    }

    public int getMinLength() {
	return minLength;
    }

    public int getMaxLenth() {
	return maxLenth;
    }
}

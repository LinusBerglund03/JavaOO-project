package se.liu.linbe144_samst822.jumpyroad;

import se.liu.linbe144_samst822.jumpyroad.segments.AbstractSegment;
import se.liu.linbe144_samst822.jumpyroad.segments.Forrest;
import se.liu.linbe144_samst822.jumpyroad.segments.River;
import se.liu.linbe144_samst822.jumpyroad.segments.Road;
import se.liu.linbe144_samst822.jumpyroad.segments.SegmentTypes;
import se.liu.linbe144_samst822.jumpyroad.segments.StartSegment;

import java.util.Random;


/**
 * Generates a blueprint of Segments
 * */
public class SegmentGenerator
{
    private Random random = new Random();
    private AbstractSegment segment = null;
    private GamePanel gamePanel;

    public SegmentGenerator(GamePanel gamePanel) {
	this.gamePanel = gamePanel;
    }

    /** Generates a random segment */
    public AbstractSegment generateSegmentLayout(){
	int randomIndex = random.nextInt(1, SegmentTypes.values().length);
	switch (SegmentTypes.values()[randomIndex]){
	    case START -> segment = new StartSegment(gamePanel);
	    case FORREST -> segment = new Forrest(gamePanel);
	    case RIVER -> segment = new River(gamePanel);
	    case ROAD -> segment = new Road(gamePanel);
	    case null, default -> {
		System.out.println("Error generate segment layout switch");
		System.exit(2);
	    }
	}
	return segment;
    }

    public StartSegment generateStartSegment(){
	return new StartSegment(gamePanel);
    }
}

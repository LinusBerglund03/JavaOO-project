package se.liu.linbe144_samst822.jumpyroad.segments;

import se.liu.linbe144_samst822.jumpyroad.GamePanel;

import java.util.Random;


/**
 * Generator of random or specific segment blueprints.
 * <p>
 * Length of segment defined in {@code SegmentTypes} and a random lengt is chosen
 * between those values.
 * */
public class SegmentGenerator
{
    private Random random = null;
    private AbstractSegment segment = null;
    private GamePanel gamePanel;

    public SegmentGenerator(GamePanel gamePanel, final Random random) {
	this.gamePanel = gamePanel;
	this.random = random;
    }

    /** Generates a random segment */
    public AbstractSegment generateSegmentLayout(){
	int randomIndex = random.nextInt(1, SegmentTypes.values().length);
	switch (SegmentTypes.values()[randomIndex]){
	    case START -> segment = new StartSegment();
	    case FOREST -> segment = new Forest(gamePanel);
	    case RIVER -> segment = new River();
	    case ROAD -> segment = new Road();
	    case null, default -> {
		System.out.println("Error generate segment layout switch");
		System.exit(2);
	    }
	}
	return segment;
    }

    public StartSegment generateStartSegment(){
	return new StartSegment();
    }
}

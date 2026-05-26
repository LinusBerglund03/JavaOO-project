package se.liu.linbe144_samst822.jumpyroad.segments;

import java.util.Random;


/**
 * Generator of random or specific segment blueprints.
 * <p>
 * Length of segment defined in {@code SegmentTypes} and a random lengt is chosen
 * between those values.
 * */
public class SegmentGenerator
{
    private static final Random RANDOM = new Random();
    private AbstractSegment segment = null;

    public SegmentGenerator() {

    }

    /** Generates a random segment */
    public AbstractSegment generateSegmentLayout(){
	int randomIndex = RANDOM.nextInt(1, SegmentTypes.values().length);
	switch (SegmentTypes.values()[randomIndex]){
	    case START -> segment = new StartSegment();
	    case FOREST -> segment = new Forest();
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

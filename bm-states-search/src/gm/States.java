package gm;

import java.util.Arrays;
import java.util.stream.Collectors;

/**
 * Provides the input text (U.S. 50 state names) for searching.
 * The getText() method returns a single comma-and-space separated String.
 */
public class States {
    private static final String[] STATES = new String[]{
        "Alabama","Alaska","Arizona","Arkansas","California","Colorado","Connecticut",
        "Delaware","Florida","Georgia","Hawaii","Idaho","Illinois","Indiana","Iowa",
        "Kansas","Kentucky","Louisiana","Maine","Maryland","Massachusetts","Michigan",
        "Minnesota","Mississippi","Missouri","Montana","Nebraska","Nevada",
        "New Hampshire","New Jersey","New Mexico","New York","North Carolina",
        "North Dakota","Ohio","Oklahoma","Oregon","Pennsylvania","Rhode Island",
        "South Carolina","South Dakota","Tennessee","Texas","Utah","Vermont",
        "Virginia","Washington","West Virginia","Wisconsin","Wyoming"
    };

    /**
     * Returns the full text to search as a single String.
     * States are joined with ", " (comma + space).
     */
    public static String getText () {
        return Arrays.stream(STATES).collect(Collectors.joining(", "));
    }

    /**
     * Returns a defensive copy of the array of 50 states.
     */
    public static String[] getStatesArray () {
        return Arrays.copyOf(STATES, STATES.length);
    }
}

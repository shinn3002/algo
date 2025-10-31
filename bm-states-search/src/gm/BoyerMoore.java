package gm;

import java.util.ArrayList;
import java.util.List;

/**
 * Boyer–Moore string search (bad character rule only).
 * 
 * This implementation:
 * - Builds a last-occurrence table for ASCII (size 256), initialized to -1.
 * - Compares from right to left.
 * - On mismatch, shifts by max(1, j - last[textChar]).
 * - On match, records the starting index and shifts by 1 to allow overlapping matches.
 *
 * Indices returned are 0-based within the single large text.
 */
public class BoyerMoore {
    private static final int ASCII_SIZE = 256;

    /**
     * Searches for all occurrences of pattern in text using the bad character rule.
     * @param text the text to search within
     * @param pattern the pattern to find
     * @return list of starting indices (0-based) where pattern occurs; empty if none
     * @throws IllegalArgumentException if pattern is null/empty or longer than text
     */
    public static List<Integer> search (String text, String pattern) {
        if (text == null) text = "";
        if (pattern == null || pattern.length() == 0) {
            throw new IllegalArgumentException("Pattern must be non-empty.");
        }
        if (pattern.length() > text.length()) {
            return new ArrayList<>();
        }

        int[] last = buildLast(pattern);
        List<Integer> matches = new ArrayList<>();

        int n = text.length();
        int m = pattern.length();
        int i = 0; // index in text for current alignment (start position)

        while (i <= n - m) {
            int j = m - 1; // index in pattern
            while (j >= 0 && pattern.charAt(j) == text.charAt(i + j)) {
                j--;
            }
            if (j < 0) {
                // match found at i
                matches.add(i);
                // shift by 1 to allow overlapping matches
                i += 1;
            } else {
                char badChar = text.charAt(i + j);
                int lastOccur = last[badChar < ASCII_SIZE ? badChar : 0]; // guard non-ASCII
                int shift = Math.max(1, j - lastOccur);
                i += shift;
            }
        }
        return matches;
    }

    /**
     * Builds the last-occurrence table for the given pattern.
     * Table length is ASCII_SIZE (256). Unseen characters have -1.
     */
    private static int[] buildLast (String pattern) {
        int[] last = new int[ASCII_SIZE];
        for (int i = 0; i < ASCII_SIZE; i++) {
            last[i] = -1;
        }
        for (int i = 0; i < pattern.length(); i++) {
            char c = pattern.charAt(i);
            if (c < ASCII_SIZE) {
                last[c] = i;
            }
        }
        return last;
    }
}

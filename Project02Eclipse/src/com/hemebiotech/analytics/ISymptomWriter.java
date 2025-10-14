package com.hemebiotech.analytics;


import java.util.Map;

/** Anything that will write symptoms on a new file
 * The implementation uses a list that is already set in order and cleaned of duplications */

public interface ISymptomWriter {
    // if the map is not empty, write its entry on a new file
    void writeSymptoms(Map<String, Integer> symptoms);
}

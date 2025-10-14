package com.hemebiotech.analytics;

import java.util.List;
import java.util.Map;

/** Anything than can order a list of symptoms and their occurrences into a map<String><Integer>
 *
 * It will return the map*/

public interface ISymptomSorter {
    /**
     * If no data is available, return an empty map
     *
     * @return a sorted set of entry with all Symptoms and their occurrences
     */
    Map<String, Integer> getMapSorted(List<String> SymptomList);
}

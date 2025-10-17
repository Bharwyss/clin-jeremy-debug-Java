package com.hemebiotech.analytics;

import java.util.*;

/** Simple implementation of the ISymptomSorter interface
 * Create a map from a list of symptoms */
public class SortSymptomDataFromList implements ISymptomSorter {
    @Override
    public Map<String, Integer> getMapSorted(List<String> symptomList) {
        if (symptomList == null) {
            return Collections.emptyMap();
        }
        SortedMap<String, Integer> symptomsMap = new TreeMap<>();
        // For each entry of the list, update the map with the symptom name and their occurrences
        for (String symptom : symptomList) {
            // If the symptom doesn't exist in the map yet, add it as a key, and add one as value
            if(!symptomsMap.containsKey(symptom)) {
                symptomsMap.put(symptom, 1);
            } else { // If it already exists on the map, update the value
                int newValue = symptomsMap.get(symptom) + 1;
                symptomsMap.put(symptom, newValue);
            }
        }
        return symptomsMap;
    }
}

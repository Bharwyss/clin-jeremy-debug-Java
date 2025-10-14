package com.hemebiotech.analytics;

import java.util.List;
import java.util.Map;

public class Main {
	public static void main(String args[]) throws Exception {
		ReadSymptomDataFromFile symptomReader = new ReadSymptomDataFromFile("symptoms.txt");
		List<String> symptomsList = symptomReader.getSymptoms();

		SortSymptomDataFromList symptomSorter = new SortSymptomDataFromList();
		Map<String, Integer> symptomMap = symptomSorter.getMapSorted(symptomsList);

		WriteSymptomDataToFile symptomWriter = new WriteSymptomDataToFile();
		symptomWriter.writeSymptoms(symptomMap);
	}
}

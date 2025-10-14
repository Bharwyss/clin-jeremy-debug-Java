package com.hemebiotech.analytics;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Map;

/** Simple implementation of the ISymptomWriter interface
 * Open a writer and use the map passed down as an argument to write on a new file with a for each loop
 * then close the writer*/

public class WriteSymptomDataToFile implements ISymptomWriter {
    @Override
    public void writeSymptoms(Map<String, Integer> symptoms) {
        try {
            FileWriter writer = new FileWriter ("result.out");
            // For each entry of the symptom map, write a new line on the file as key : value
            for (Map.Entry<String, Integer> entry : symptoms.entrySet()) {
                writer.write(entry.getKey() + ": " + entry.getValue() + "\n");
            }
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
}

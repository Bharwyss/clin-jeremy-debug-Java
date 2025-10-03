package com.hemebiotech.analytics;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;

public class AnalyticsCounter
{

	/** Field **/
	// Counts for specific symptoms to test
	private static int headacheCount = 0;
	private static int rashCount = 0;
	private static int pupilCount = 0;
	
	public static void main(String args[]) throws Exception
	{
		// Creating a reader to get symptoms list from the file
		BufferedReader reader = new BufferedReader (new FileReader("symptoms.txt"));
		String line = reader.readLine();

		// While there is a line to read, read it, print it, and print the count of specific symptoms
		while (line != null)
		{
			System.out.println("symptom from file: " + line);
			if (line.equals("headache"))
			{
				headacheCount++;
				System.out.println("number of headaches: " + headacheCount);
			}
			else if (line.equals("rash"))
			{
				rashCount++;
				System.out.println("number of rash: " + rashCount);
			}
			else if (line.contains("pupils"))
			{
				pupilCount++;
				System.out.println("number of pupils: " + pupilCount);
			}

			line = reader.readLine();
		}

		reader.close(); // Closing the reader as an upstanding citizen

		// Creating a new file with the results
		FileWriter writer = new FileWriter ("result.out");
		writer.write("headache: " + headacheCount + "\n");
		writer.write("rash: " + rashCount + "\n");
		writer.write("dialated pupils: " + pupilCount + "\n");

		// Closing the reader and writer like an upstanding citizen
		reader.close();
		writer.close();
	}

}

package CoA2026;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class Day01 {

	public static void main(String[] args) {
		Path filePath = Path.of("Input2026_01.txt");
		List<String> input = new LinkedList<String>();

		try (BufferedReader reader = Files.newBufferedReader(filePath)) {
			String line;
			while ((line = reader.readLine()) != null) {
				input.add(line);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		System.out.println("Ergebnis Teil 1: " + getIDs(input, true));
		System.out.println("Ergebnis Teil 2: " + getIDs(input, false));
	}

	private static Integer getIDs(List<String> input, boolean order) {
		List<String> numbers = new LinkedList<>(input.stream().distinct().toList());
		List<Integer> counts = new LinkedList<>();

		// Häufigkeit berechnen
		for (String number : numbers) {
			int value = Integer.valueOf(Collections.frequency(input, number));
			counts.add(value);
		}
	
		// Listen sortieren
	    for (int i = 0; i < numbers.size(); i++) {
	        for (int j = i + 1; j < counts.size(); j++) {
	            if (counts.get(j) > counts.get(i)) {
	                Collections.swap(counts, i, j);
	                Collections.swap(numbers, i, j);
	            }
	        }
	    }
	    
	    if (order) { // most common
	    	return Integer.parseInt(numbers.get(0)) * Integer.parseInt(numbers.get(1)) * Integer.parseInt(numbers.get(2));
	    } else { // least common
	    	return Integer.parseInt(numbers.get(numbers.size() - 1)) 
	    			* Integer.parseInt(numbers.get(numbers.size() - 2)) 
	    			* Integer.parseInt(numbers.get(numbers.size() - 3));
	    }
	}
}

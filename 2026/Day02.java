package CoA2026;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedList;
import java.util.List;

public class Day02 {
	public static void main(String[] args) {
		Path filePath = Path.of("Input2026_02.txt");
		List<String> input = new LinkedList<String>();

		try (BufferedReader reader = Files.newBufferedReader(filePath)) {
			String line;
			while ((line = reader.readLine()) != null) {
				input.add(line);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		System.out.println("Ergebnis Teil 1: " + getDistance(input, "roygbv"));
	}

	private static Integer getDistance(List<String> input, String code) {
		char[] tmp = code.toCharArray();
		
		int position = 0;
		int distance = 0;
		String program = input.get(0);
		
		for (char c : program.toCharArray()) {
			int newPosition = -1;
			
			// Position des nächsten Buchstabens berechnen
			for (int i = 0; i < tmp.length; i++) {
				if (tmp[i] == c) { newPosition = i; break;}			
			}
			
			//Distanz berechnen
			if (position == newPosition) { 
				distance += tmp.length;
			} else if (newPosition < position) {
				distance += (tmp.length - position + newPosition);
			} else { 
				distance += (newPosition - position); 
			}
			
			// Position updaten
			position = newPosition;
		}
		
		return distance;
	}
}

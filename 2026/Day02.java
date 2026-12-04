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
		
		System.out.println("Ergebnis Teil 1: " + getDistance(input.get(0), "roygbv"));
		System.out.println("Ergebnis Teil 2: " + rearrangeDistance(input.get(0), "roygbv"));
	}

	private static Integer rearrangeDistance(String program, String code) {
		String newProgram = "";
		
		newProgram += updateProgram((int) program.chars().filter(c -> c == 'r').count(), 'r');
		newProgram += updateProgram((int) program.chars().filter(c -> c == 'v').count(), 'v');
		newProgram += updateProgram((int) program.chars().filter(c -> c == 'b').count(), 'b');
		newProgram += updateProgram((int) program.chars().filter(c -> c == 'g').count(), 'g');
		newProgram += updateProgram((int) program.chars().filter(c -> c == 'y').count(), 'y');
		newProgram += updateProgram((int) program.chars().filter(c -> c == 'o').count(), 'o');
		
		return getDistance(newProgram, code);
	}

	private static String updateProgram(int count, char c) {
		 return String.valueOf(c).repeat(count);
	}

	private static Integer getDistance(String program, String code) {
		char[] tmp = code.toCharArray();
		
		int position = 0;
		int distance = 0;
		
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

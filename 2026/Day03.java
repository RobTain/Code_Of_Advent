package CoA2026;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedList;
import java.util.List;

public class Day03 {
	
	public static void main(String[] args) {
		Path filePath = Path.of("Input2026_03.txt");
		List<String> input = new LinkedList<String>();

		try (BufferedReader reader = Files.newBufferedReader(filePath)) {
			String line;
			while ((line = reader.readLine()) != null) {
				input.add(line);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		System.out.println("Ergebnis Teil 1: " + calcSquares(input));
	}

	private static Integer calcSquares(List<String> input) {
		
		int squares = 0;
		
		char[][] map = new char[input.size()][];
	    for (int i = 0; i < input.size(); i++) {
	        map[i] = input.get(i).toCharArray();
	    }
		
		for (int i = 0; i < map.length; i++) {
			for (int j = 0; j < map[i].length; j++) {
				if (map[i][j] == '#') { // Baum gefunden
					 for (int x = i + 1; x < map.length; x++) {
		                    for (int y = 0; y < map[x].length; y++) {
		                        if (map[x][y] == '#') {
		                        	if (y > j && Math.abs(y - j) == Math.abs(x - i)) {
		                                if (map[x][j] == '#' && map[i][y] == '#') {
		                                    squares++;
		                                }
		                            }
		                        }
		                    }
		                }
		            }
		        }
		    }

		return squares;
	}

}

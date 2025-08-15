package lesson;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ProgrammingStyleExercise {
    
    public static void main(String[] args) {
		Scanner in = new Scanner(System.in);

        List<String> stopWords = new ArrayList<>();
        try {
        	File fin = new File("stop_word.txt");
            BufferedReader reader = new BufferedReader(new FileReader("stop_words.txt"));
            String line = reader.readLine();
            while (line != null) {
                String[] words = line.split(",");
                for (String word : words) {
                    stopWords.add(word);
                }
                line = reader.readLine();
            }
            reader.close();
        } catch (Exception e) {
            System.err.println("Error reading stop words file: " + e.getMessage());
            System.exit(1);
        }
        String filename = args[0];
        List<List<String>> wordFreqs = new ArrayList<>();
        try {
            BufferedReader reader = new BufferedReader(new FileReader(filename));
            String line = reader.readLine();
            while (line != null) {
                int startChar = -1;
                for (int i = 0; i < line.length(); i++) {
                    char c = line.charAt(i);
                    if (startChar == -1) {
                        if (Character.isLetterOrDigit(c)) {
                            startChar = i;
                        }
                    } else {
                        if (!Character.isLetterOrDigit(c)) {
                            boolean found = false;
                            String word = line.substring(startChar, i).toLowerCase();
                            if (!stopWords.contains(word)) {
                                for (List<String> pair : wordFreqs) {
                                    if (word.equals(pair.get(0))) {
                                        int freq = Integer.parseInt(pair.get(1)) + 1;
                                        pair.set(1, String.valueOf(freq));
                                        found = true;
                                        break;
                                    }
                                }
                                if (!found) {
                                    List<String> newPair = new ArrayList<>();
                                    newPair.add(word);
                                    newPair.add("1");
                                    wordFreqs.add(newPair);
                                }
                            }
                            startChar = -1;
                        }
                    }
                }
                line = reader.readLine();
            }
            reader.close();
        } catch (Exception e) {
            System.err.println("Error reading input file: " + e.getMessage());
            System.exit(1);
        }
        // Sort the word frequency list
        for (int i = 0; i < wordFreqs.size(); i++) {
            for (int j = i + 1; j < wordFreqs.size(); j++) {
                int freq1 = Integer.parseInt(wordFreqs.get(i).get(1));
                int freq2 = Integer.parseInt(wordFreqs.get(j).get(1));
                if (freq1 < freq2) {
                    List<String> temp = wordFreqs.get(i);
                    wordFreqs.set(i, wordFreqs.get(j));
                    wordFreqs.set(j, temp);
                }
            }
        }
        // Print the top 25 words by frequency
        for (int i = 0; i < 25 && i < wordFreqs.size(); i++) {
            System.out.println(wordFreqs.get(i).get(0) + " - " + wordFreqs.get(i).get(1));
        }
    }
    
}

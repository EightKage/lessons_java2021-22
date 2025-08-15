package lesson;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class WordFrequency {
    
    // The global list of [word, frequency] pairs
    static List<List<String>> word_freqs = new ArrayList<>();
    
    // The list of stop words
    static List<String> stop_words = new ArrayList<>();
    
    public static void main(String[] args) throws IOException {
        
        // Read stop words from file
        try(BufferedReader br = new BufferedReader(new FileReader("stop_words.txt"))) {
            String line = br.readLine();
            while (line != null) {
                String[] words = line.split(",");
                Collections.addAll(stop_words, words);
                line = br.readLine();
            }
        }
        
        // Add lowercase alphabets to stop words list
        for (char ch = 'a'; ch <= 'z'; ch++) {
            stop_words.add(Character.toString(ch));
        }
        
        // Iterate through the file one line at a time
        try(BufferedReader br = new BufferedReader(new FileReader(args[0]))) {
            String line = br.readLine();
            while (line != null) {
                int start_char = -1;
                for (int i = 0; i < line.length(); i++) {
                    char c = line.charAt(i);
                    if (start_char == -1) {
                        if (Character.isLetterOrDigit(c)) {
                            // We found the start of a word
                            start_char = i;
                        }
                    } else {
                        if (!Character.isLetterOrDigit(c)) {
                            // We found the end of a word. Process it
                            boolean found = false;
                            String word = line.substring(start_char, i).toLowerCase();
                            // Ignore stop words
                            if (!stop_words.contains(word)) {
                                int pair_index = 0;
                                // Let's see if it already exists
                                for (List<String> pair : word_freqs) {
                                    if (word.equals(pair.get(0))) {
                                        int freq = Integer.parseInt(pair.get(1)) + 1;
                                        pair.set(1, Integer.toString(freq));
                                        found = true;
                                        break;
                                    }
                                    pair_index++;
                                }
                                if (!found) {
                                    List<String> new_pair = new ArrayList<>();
                                    new_pair.add(word);
                                    new_pair.add("1");
                                    word_freqs.add(new_pair);
                                } else if (word_freqs.size() > 1) {
                                    // We may need to reorder
                                    for (int n = pair_index - 1; n >= 0; n--) {
                                        if (Integer.parseInt(word_freqs.get(pair_index).get(1)) > 
                                                Integer.parseInt(word_freqs.get(n).get(1))) {
                                            // Swap
                                            Collections.swap(word_freqs, n, pair_index);
                                            pair_index = n;
                                        }
                                    }
                                }
                            }
                            // Let's reset
                            start_char = -1;
                        }
                    }
                }
                line = br.readLine();
            }
        }
        
        // Sort by frequency and print top 25 words
        Collections.sort(word_freqs, (a, b) -> Integer.compare(Integer.parseInt(b.get(1)), Integer.parseInt(a.get(1))));
        for (int i = 0; i < 25 && i < word_freqs.size(); i++) {
            System.out.println(word_freqs.get(i).get(0) + " - " + word_freqs.get(i).get(1));
        }
    }

}



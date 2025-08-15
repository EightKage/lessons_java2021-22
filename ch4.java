package lesson;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.List;

public class ch4 {
    public static List<String[]> word_freqs = new ArrayList<>();
    public static List<String> stop_words = new ArrayList<>();
    int num_words = 25;

    public static void main(String[] args) {
        try {
            Scanner stopWordsFile = new Scanner(new File("stop_words.txt"));
            String stopWords = stopWordsFile.nextLine();
            for (String stopWord : stopWords.split(",")) {
                stop_words.add(stopWord);
            }
            for (char c = 'a'; c <= 'z'; c++) {
                stop_words.add(Character.toString(c));
            }
            Scanner inputFile = new Scanner(new File(args[0]));
            while (inputFile.hasNextLine()) {
                String line = inputFile.nextLine();
                int start_char = -1;
                for (int i = 0; i < line.length(); i++) {
                    char c = line.charAt(i);
                    if (start_char == -1) {
                        if (Character.isLetterOrDigit(c)) {
                            start_char = i;
                        }
                    } else {
                        if (!Character.isLetterOrDigit(c)) {
                            String word = line.substring(start_char, i).toLowerCase();
                            if (!stop_words.contains(word)) {
                                int pair_index = -1;
                                boolean found = false;
                                for (int j = 0; j < word_freqs.size(); j++) {
                                    if (word_freqs.get(j)[0].equals(word)) {
                                        pair_index = j;
                                        found = true;
                                        break;
                                    }
                                }
                                if (found) {
                                    word_freqs.get(pair_index)[1] = Integer.toString(
                                            Integer.parseInt(word_freqs.get(pair_index)[1]) + 1
                                    );
                                } else {
                                    word_freqs.add(new String[] { word, "1" });
                                }
                                if (word_freqs.size() > 1) {
                                    for (int n = pair_index - 1; n >= 0; n--) {
                                        if (Integer.parseInt(word_freqs.get(pair_index)[1]) >
                                                Integer.parseInt(word_freqs.get(n)[1])) {
                                            String[] temp = word_freqs.get(n);
                                            word_freqs.set(n, word_freqs.get(pair_index));
                                            word_freqs.set(pair_index, temp);
                                            pair_index = n;
                                        }
                                    }
                                }
                                start_char = -1;
                            }
                        }
                    }
                }
            }
        }
    }


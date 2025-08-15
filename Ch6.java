package lesson;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Ch6{

    private static List<Map.Entry<String, Integer>> sort(Map<String, Integer> cnt) {
        List<Map.Entry<String, Integer>> sorted = new ArrayList<>(cnt.entrySet());
        Collections.sort(sorted, new Comparator<Map.Entry<String, Integer>>() {
            public int compare(Map.Entry<String, Integer> w1, Map.Entry<String, Integer> w2) {
                return w2.getValue().compareTo(w1.getValue());
            }
        });
        return sorted;
    }

    private static Map<String, Integer> count(List<String> stopWordsRemoved) {
        Map<String, Integer> cnt = new HashMap<>();
        for (String word : stopWordsRemoved) {
            if (cnt.containsKey(word)) {
                cnt.put(word, cnt.get(word) + 1);
            } else {
                cnt.put(word, 1);
            }
        }
        return cnt;
    }

    private static List<String> remove(List<String> wordList) throws FileNotFoundException {
        List<String> stopWords = new ArrayList<>();
        Scanner stop_word = new Scanner(new File("stop_word.txt"));
        while (stop_word.hasNext()) {
            stopWords.addAll(Arrays.asList(stop_word.next().split(",")));
        }
        for (char ch = 'a'; ch <= 'z'; ch++) {
            stopWords.add(String.valueOf(ch));
        }
        List<String> stopWordsRemoved = new ArrayList<>();
        for (String word : wordList) {
            if (!stopWords.contains(word)) {
                stopWordsRemoved.add(word);
            }
        }
        return stopWordsRemoved;
    }

    private static List<String> scan(String filteredContent) {
        return Arrays.asList(filteredContent.split(" "));
    }

   private static String filter(String fileContent) {
	   	Pattern p = Pattern.compile("[\\W_]+"); //replaces
        Matcher m = p.matcher(fileContent);
        return m.replaceAll(" ").toLowerCase();
    }

    private static String readFile(String fileName) throws FileNotFoundException {
        Scanner pride_and_prejudice = new Scanner(new File("pride-and-prejudice.txt"));
        StringBuilder fileContent = new StringBuilder();
        while (pride_and_prejudice.hasNext()) {
            fileContent.append(" " + pride_and_prejudice.next());
        }
        return fileContent.toString(); 
    }
    
    private static void print(List<Map.Entry<String, Integer>> sorted) {
    	for (int k = 0; k < 25; k++) {
    		System.out.println(sorted.get(k).getKey() + " - " + sorted.get(k).getValue());
        }
    }

    public static void main (String[] args) throws FileNotFoundException {
    	Ch6 test = new Ch6();
    	String fileName = " ";
		test.print(test.sort(test.count(test.remove(test.scan(test.filter(test.readFile(fileName)))))));
    	
      }
  }

package lesson;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import java.util.regex.Pattern;

public class WordFrequencyAnalyzer {
    
    private static String readTextFile(String filePath) throws IOException {
        return new String(Files.readAllBytes(Paths.get(filePath)));
    }
    
    private static String filterCharsAndNormalize(String strData) {
        Pattern pattern = Pattern.compile("[\\W_]+");
        return pattern.matcher(strData.toLowerCase()).replaceAll(" ");
    }
    
    private static List<String> scan(String strData) {
        return Arrays.asList(strData.split("\\s+"));
    }
    
    private static List<String> removeStopWords(List<String> wordList) throws IOException {
        String stopWordsFilePath = "../stop_words.txt";
        String[] stopWords = new String(Files.readAllBytes(Paths.get(stopWordsFilePath))).split(",");
        Set<String> stopWordsSet = new HashSet<>(Arrays.asList(stopWords));
        for (char c = 'a'; c <= 'z'; c++) {
            stopWordsSet.add(Character.toString(c));
        }
        wordList.removeAll(stopWordsSet);
        return wordList;
    }
    
    private static Map<String, Integer> calculateWordFrequencies(List<String> wordList) {
        Map<String, Integer> wordFreqs = new HashMap<>();
        for (String w : wordList) {
            wordFreqs.put(w, wordFreqs.getOrDefault(w, 0) + 1);
        }
        return wordFreqs;
    }
    
    private static List<Map.Entry<String, Integer>> sortWordFreqs(Map<String, Integer> wordFreqs) {
        List<Map.Entry<String, Integer>> sortedWordFreqs = new ArrayList<>(wordFreqs.entrySet());
        sortedWordFreqs.sort(Map.Entry.comparingByValue(Comparator.reverseOrder()));
        return sortedWordFreqs;
    }
    
    private static void printWordFreqs(List<Map.Entry<String, Integer>> wordFreqs, int numWords) {
        for (int i = 0; i < numWords && i < wordFreqs.size(); i++) {
            System.out.println(wordFreqs.get(i).getKey() + " - " + wordFreqs.get(i).getValue());
        }
    }
    
    public static void main(String[] args) throws IOException {
        String filePath = args[0];
        int numWords = 25;
        printWordFreqs(sortWordFreqs(calculateWordFrequencies(removeStopWords(scan(filterCharsAndNormalize(readTextFile(filePath)))))), numWords);
    }
}

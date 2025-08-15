package lesson;
import java.util.*;
import java.util.regex.*;
import java.io.*;

public class TFExercise {

    public static void main(String[] args) throws Exception {
        WordFrequencyController wfController = new WordFrequencyController(args[0]);
        wfController.run();
    }
}

class DataStorageManager {
    private String _data;

    public DataStorageManager(String path_to_file) throws Exception {
        File file = new File(path_to_file);
        Scanner sc = new Scanner(file);
        StringBuilder sb = new StringBuilder();

        while (sc.hasNextLine()) {
            sb.append(sc.nextLine()).append("\n");
        }

        sc.close();
        String fileContent = sb.toString();
        Pattern pattern = Pattern.compile("[\\W_]+");
        String cleanedContent = pattern.matcher(fileContent).replaceAll(" ").toLowerCase();
        this._data = cleanedContent;
    }

    public String[] words() {
        return this._data.split("\\s+");
    }

    public String info() {
        return "DataStorageManager: My major data structure is a " + this._data.getClass().getName();
    }
}

class StopWordManager {
    private List<String> _stopWords = new ArrayList<>();

    public StopWordManager() throws Exception {
        File file = new File("../stop_words.txt");
        Scanner sc = new Scanner(file);
        String stopWordsContent = sc.nextLine();
        this._stopWords = Arrays.asList(stopWordsContent.split(","));

        for (char c = 'a'; c <= 'z'; c++) {
            this._stopWords.add(String.valueOf(c));
        }

        sc.close();
    }

    public boolean isStopWord(String word) {
        return this._stopWords.contains(word);
    }

    public String info() {
        return "StopWordManager: My major data structure is a " + this._stopWords.getClass().getName();
    }
}

class WordFrequencyManager {
    private Map<String, Integer> _wordFreqs = new HashMap<>();

    public void incrementCount(String word) {
        if (this._wordFreqs.containsKey(word)) {
            this._wordFreqs.put(word, this._wordFreqs.get(word) + 1);
        } else {
            this._wordFreqs.put(word, 1);
        }
    }

    public List<Map.Entry<String, Integer>> sorted() {
        List<Map.Entry<String, Integer>> sortedList = new ArrayList<>(this._wordFreqs.entrySet());
        sortedList.sort(Collections.reverseOrder(Map.Entry.comparingByValue()));
        return sortedList;
    }

    public String info() {
        return "WordFrequencyManager: My major data structure is a " + this._wordFreqs.getClass().getName();
    }
}

class WordFrequencyController {
    private DataStorageManager _storageManager;
    private StopWordManager _stopWordManager;
    private WordFrequencyManager _wordFreqManager;

    public WordFrequencyController(String path_to_file) throws Exception {
        this._storageManager = new DataStorageManager(path_to_file);
        this._stopWordManager = new StopWordManager();
        this._wordFreqManager = new WordFrequencyManager();
    }

    public void run() {
        String[] words = this._storageManager.words();

        for (String word : words) {
            if (!this._stopWordManager.isStopWord(word)) {
                this._wordFreqManager.incrementCount(word);
            }
        }

        List<Map.Entry<String, Integer>> wordFreqs = this._wordFreqManager.sorted();

        for (int i = 0; i < 25; i++) {
            Map.Entry<String, Integer> entry = wordFreqs.get(i);
            System.out.println(entry.getKey() + " - " + entry.getValue());
        }

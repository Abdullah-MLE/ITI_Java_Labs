
import java.util.*;

public class WordsDictionary {

    private final Map<Character, Set<String>> dictionary;

    public WordsDictionary() {
        dictionary = new TreeMap<>();
        for (char c = 'a'; c <= 'z'; c++) {
            dictionary.put(c, new TreeSet<>(String.CASE_INSENSITIVE_ORDER));
        }
    }

    public void addWord(String word) {
        if (word == null) {
            return;
        }
        String trimmed = word.trim();
        if (trimmed.isEmpty()) {
            return;
        }
        char str[] = trimmed.toCharArray();
        for (char c : str) {
            char cLower = Character.toLowerCase(c);
            if (cLower < 'a' || cLower > 'z') {
                System.out.println("sentence must be english only");
                return;
            }
        }
        char key = Character.toLowerCase(trimmed.charAt(0));
        if (dictionary.containsKey(key)) {
            dictionary.get(key).add(trimmed);
        } else {
            System.out.println("Invalid Key " + key);
        }
    }

    public void printAll() {
        dictionary.forEach((key, val) -> {
            System.out.println("key=" + key + " | val=" + val);
        });
    }

    public void printWordsOfKey(char letter) {
        char key = Character.toLowerCase(letter);
        Set<String> words = dictionary.get(key);
        if (words == null) {
            System.out.println("Invalid letter: " + letter);
            return;
        }
        System.out.println(key + ": " + words);
    }

    public static void main(String[] args) {
        WordsDictionary wordDict = new WordsDictionary();

        wordDict.addWord("Apple");
        wordDict.addWord("apple");
        wordDict.addWord("apricot");
        wordDict.addWord("Banana");
        wordDict.addWord("blueberry");
        wordDict.addWord("Blackberry");
        wordDict.addWord("Dabrshote");
        wordDict.addWord("oubour");
        wordDict.addWord("Helwan");
        wordDict.addWord("Hadayek Helwan");
        wordDict.addWord("حلوان");

        System.out.println("=== All Letters and Words ===");
        wordDict.printAll();

        System.out.println("\n=== Words starting with 'b' ===");
        wordDict.printWordsOfKey('b');

        System.out.println("\n=== Words starting with 'A' ===");
        wordDict.printWordsOfKey('A');
    }
}

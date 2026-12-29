package lab4;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

class Dictionary {
    Map<Character, Set<String>> wordsCollections;
    Dictionary() {
        wordsCollections = new TreeMap<>();
    }

    boolean addWord (String word) {
        if (word == null || word.isBlank()) return false;
        word = word.trim().toUpperCase();
        char character = word.charAt(0);
        wordsCollections.putIfAbsent(character, new TreeSet<>());
        return wordsCollections.get(character).add(word);
    }

    boolean findWord(String word) {
        if (word == null || word.isBlank()) return false;
        word = word.trim().toUpperCase();
        String target = word;
        return wordsCollections.get(word.charAt(0)).stream().anyMatch(dWord -> target.equals(dWord));
    }

    void printCharacterWords(char key) {
        key = Character.toUpperCase(key);
        Set<String> words = wordsCollections.get(key);
        if (words != null) {
            words.forEach(System.out::println);
        } else {
            System.out.println("No words found for: " + key);
        }
    }
    void printAllDictionary() {
        wordsCollections.forEach( (key, words) -> {
            System.out.println(key + ": ");
            words.forEach(System.out::println);
        });
    }
}
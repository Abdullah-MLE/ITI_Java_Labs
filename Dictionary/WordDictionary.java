package Dictionary;
import java.util.*;

public class WordDictionary {
    private final Map<Character, Collection <String>> wordDictionary = new TreeMap<>();
    public WordDictionary (){
        for(char alphabet ='a' ; alphabet<='z'; alphabet++ ){
            wordDictionary.put(alphabet , new TreeSet<String>());
        }
    }
    public boolean addWord (String word){
        if(word.isEmpty()) return false;
        char firstLetter = word.toLowerCase().charAt(0);
       Collection<String> words =  wordDictionary.get(firstLetter);
        if(words != null) {
           return words.add(word.toLowerCase());
        }
        return false;
    }

    public void displayAll(){
        wordDictionary.forEach((k,v) -> {
            if(!v.isEmpty()) {
                System.out.println(k + " " + v);
            }
        });
    }


    public void displayValues (char alphabet) {
        alphabet = Character.toLowerCase(alphabet);
        Collection<String> kc = wordDictionary.get(alphabet);
        if(kc != null){
            System.out.println(alphabet+": "+kc);
        }

    }

    public static void main (String [] args){
        WordDictionary wd = new WordDictionary();

        System.out.println("\n====== Check =====\n");
        System.out.println(wd.addWord("!Apple"));
        System.out.println(wd.addWord("Apple"));

        wd.addWord("Book");
        wd.addWord("Computer");
        wd.addWord("Ocean");
        wd.addWord("Mountain");
        wd.addWord("Journey");
        wd.addWord("Freedom");
        wd.addWord("Wisdom");
        wd.addWord("Courage");
        wd.addWord("Happiness");
        wd.addWord("Mystery");
        wd.addWord("Adventure");
        wd.addWord("Discovery");
        wd.addWord("Knowledge");
        wd.addWord("Creativity");
        wd.addWord("Friendship");
        wd.addWord("Challenge");
        wd.addWord("Success");
        wd.addWord("Opportunity");
        wd.addWord("Experience");
        wd.addWord("Ball");
        wd.addWord("Scarce");
        wd.addWord("Fragile");
        wd.addWord("desktop");
        wd.addWord("Desktop");
        wd.addWord("Cup");
        wd.addWord("");

        System.out.println("\n====== Specific =====\n");
        wd.displayValues('a');
        wd.displayValues('C');

        System.out.println("\n====== Dictionary =====\n");
        wd.displayAll();

    }
}


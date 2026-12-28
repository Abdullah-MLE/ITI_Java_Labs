package Lab6;

import java.util.TreeMap;
import java.util.TreeSet;
import java.util.regex.Pattern;

class Dictionary {
    private TreeMap<Character, TreeSet<String>> dictionary;
    public Dictionary(){
        dictionary = new TreeMap<Character, TreeSet<String>>();
    }

    public boolean add(String word){
        if(word == null ||word.isBlank())return false;
        word = word.trim().toLowerCase();
        // take the first char at word and take it as key
        char key = word.charAt(0);
        return dictionary.computeIfAbsent(key, k -> new TreeSet<String>()).add(word);
    }

    public void printAllDictionary(){
        if(dictionary.isEmpty()){
            System.out.println("The dictionary is empty.");
        } else{
            dictionary.forEach((key, set) -> {
                System.out.println("The word in letter " + key + ":");
                set.forEach(System.out::println);
            });
        }
    }

    public void printWordsOfLetter(char letter) {
        if(Pattern.matches("[a-zA-Z]", String.valueOf(letter))){
            TreeSet<String> set = dictionary.get(Character.toLowerCase(letter));
            if(set == null){
                System.out.println("There is no words in this letter");
            } else{
                set.forEach(value -> System.out::println);
            }
        } else{
            System.out.println("Invalid Input");
        }
    }


    @Override
    public String toString() {
        return dictionary.toString();
    }
    // private boolean addWordInLetter(String word, TreeSet<String> set){
        
    // }
}

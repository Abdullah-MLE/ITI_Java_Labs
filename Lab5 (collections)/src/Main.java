import java.util.HashMap;
import java.util.Map;
import java.util.TreeSet;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

public class Main {

    public static void main(String[] args) {
//        Map<Character, TreeSet<String>> dict = new HashMap<>();
//
//        dictionaryFunctions.initMap(dict);
//
//        dictionaryFunctions.addWord(dict , "maria");
//        dictionaryFunctions.addWord(dict , "mmmm");
//        dictionaryFunctions.addWord(dict , "cat");
//        dictionaryFunctions.addWord(dict , "dog");
//
//        dictionaryFunctions.printWordsOfLetter(dict, 'm');
//
//        // ---------------------------------------
//
//        //System.out.println(dict.entrySet()); // set of keys and values
//

//
//        System.out.println("----------------------------");

        //printAll(dict);

        // --------------------------------------------

        dictionary d = new dictionary();
        d.addWord("zebra");
        d.addWord("Maria");
        d.addWord("boot");
        d.addWord("cat");
        d.addWord("apple");
        d.addWord("aaple");



        //d.printWordsOfLetter('M');
        d.printDictionary();


    }
}
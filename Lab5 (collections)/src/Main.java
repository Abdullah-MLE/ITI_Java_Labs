import java.util.HashMap;
import java.util.Map;
import java.util.TreeSet;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

public class Main {

    static void addWord(Map<Character, TreeSet<String>> map, String word)
    {

        map.getOrDefault(word.charAt(0) , new TreeSet<>()).add(word);
    }

    static void printWordsOfLetter(Map<Character, TreeSet<String>> map, Character c)
    {
        //map.get(c).forEach(w-> System.out.println(w + "\t"));

        System.out.println(c + " : " + map.get(c));
    }

    static void printAll(Map<Character, TreeSet<String>> map)
    {
        map.forEach((a,b) -> {
                    System.out.print(a + " : ");
                    System.out.println(b);

//                    b.forEach((w) -> System.out.println(w));
                }
        );
    }

    static void initMap(Map<Character, TreeSet<String>> map)
    {
        for(char i = 'a' ;i<= 'z';i++)
        {
            map.put(i,new TreeSet<>());
        }
    }

    public static void main(String[] args) {
        Map<Character, TreeSet<String>> dict = new HashMap<>();

        initMap(dict);

        addWord(dict , "maria");
        addWord(dict , "mmmm");
        addWord(dict , "cat");
        addWord(dict , "dog");

        printWordsOfLetter(dict, 'm');

        // ---------------------------------------

        //System.out.println(dict.entrySet()); // set of keys and values

        for(Map.Entry<Character,TreeSet<String>> entry : dict.entrySet())
        {
            System.out.println(entry.getKey() +" : "+  entry.getValue());
        }

        System.out.println("----------------------------");

        //printAll(dict);


    }
}
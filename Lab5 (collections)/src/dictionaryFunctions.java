import java.util.Map;
import java.util.TreeSet;

public class dictionaryFunctions
{
    static void initMap(Map<Character, TreeSet<String>> map)
    {
        for(char i = 'a' ;i<= 'z';i++)
        {
            map.put(i,new TreeSet<>());
        }
    }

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


}

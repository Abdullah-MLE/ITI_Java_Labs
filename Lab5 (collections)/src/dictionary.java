import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

// another sol adding the letter only when a word containing it is added

public class dictionary
{
    private Map<Character, TreeSet<String>> dict;

    public dictionary()
    {
        dict = new TreeMap<>();
    }

    public void addWord(String word)
    {
        Character letter = Character.toLowerCase(word.charAt(0));
        if(!dict.containsKey(letter))
            dict.put(letter , new TreeSet<>());
        dict.get(letter).add(word);
    }

    public void printWordsOfLetter(Character letter)
    {
        Character lowerCaseLetter = Character.toLowerCase(letter);
        if(dict.containsKey(lowerCaseLetter))
            System.out.println(lowerCaseLetter + " : " + dict.get(lowerCaseLetter));
        else
            System.out.println("letter has no words");
    }

    public void printDictionary()
    {
        for(Map.Entry<Character,TreeSet<String>> entry : dict.entrySet())
        {
            System.out.println(entry.getKey() +" : "+  entry.getValue());
        }
    }

}

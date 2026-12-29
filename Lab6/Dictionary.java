
import java.util.*;

public class Dictionary {
    private final Map<Character, Set<String>> myDictionary = new HashMap<>();

    public void insertWord(String word) 
    
    {


        myDictionary.computeIfAbsent(word.charAt(0), 
            key -> new TreeSet<>()
        ).add(word);
    }



    public void printDictrionary(char c)
    {

        
        if (myDictionary.containsKey(c))
        {
            System.out.println(myDictionary.get(c));
        }


        else 
        {

            System.out.println("This letter does not exist !");
        }

    }


   @Override
  public String  toString()
    {
        StringBuilder result=new StringBuilder();

        for (Map.Entry<Character,Set<String>> entry:myDictionary.entrySet())
        {
            result.append(entry.getKey());
            result.append(" = ");

            result.append(entry.getValue());

            result.append(" ");
        }
        return result.toString(); 
    }
}
class Main {
    public static void main(String[] args) 
    
    {
    
 Dictionary mDictionary= new Dictionary();

 mDictionary.insertWord("hello");
mDictionary.insertWord("hello");
mDictionary.insertWord("how");
mDictionary.insertWord("sasa");

mDictionary.insertWord("haw");
 System.out.println(mDictionary);

 mDictionary.printDictrionary('j');
        

    }
}
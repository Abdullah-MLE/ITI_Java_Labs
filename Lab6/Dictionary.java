import java.util.TreeMap;
import java.util.TreeSet;
import java.lang.String;

public class Dictionary {
private TreeMap<Character, TreeSet <String>> alphabet=new TreeMap<>();


public boolean addWord(String b){
char x=Character.toLowerCase(b.charAt(0));
boolean f=alphabet.computeIfAbsent(x,k->new TreeSet<>(String.CASE_INSENSITIVE_ORDER)).add(b);
// System.out.println(alphabet.keySet());
// System.out.println(alphabet.values());
return f;
}

@Override
public String toString(){
    return alphabet.toString();
}

public void PrintDictionary(){
    // alphabet.forEach((key,value)-> {System.out.println(key+" has values of:");
    // System.out.println(value);
    // }
    // );
alphabet.entrySet().forEach((pair)-> {System.out.println(pair.getKey()+" has values of:");
     System.out.println(pair.getValue());
     });

}

public void PrintWordsofChar(Character x){
    alphabet.entrySet().stream().filter(entry-> entry.getKey()==Character.toLowerCase(x)).forEach(entry->System.out.println(entry.getValue()));
}
    
public void removeWord(String a){
    char x=Character.toLowerCase(a.charAt(0));
   TreeSet<String>words =alphabet.get(x);
   if(words.contains(a)){
    words.remove(a);
   }
   if(words.isEmpty()){
    alphabet.remove()
    
   }
}
}

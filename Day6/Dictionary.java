import java.util.HashMap;
import java.util.Map;
import java.util.TreeSet;



public class Dictionary {
    Map<Character,TreeSet<String>> dictMap;
    Dictionary(){
        dictMap=new HashMap<>();
    }
    public void addWord(String s){  
        char firstL=Character.toUpperCase(s.charAt(0));
        if(!dictMap.containsKey(firstL)){
            dictMap.put(firstL,new TreeSet<>());
        }
        dictMap.get(firstL).add(s);
    }
    public void printSet(char c){
        dictMap.entrySet().stream()
        .forEach(e->{
            if( e.getKey() == Character.toUpperCase(c)){
                System.out.println(e.getValue());
            }
        });
    }
    public void printAll(){
        dictMap.entrySet().stream()
        .forEach(e->System.out.println(e.getKey()+" : "+e.getValue()));
    }
    public static void main(String[] args) {

        Dictionary dictionary = new Dictionary();
        dictionary.addWord("Apple");
        dictionary.addWord("Ant");
        dictionary.addWord("Basketball");
        dictionary.addWord("Cat");
        dictionary.addWord("Dreams");
        dictionary.addWord("Eman");
        dictionary.addWord("Ice");
        dictionary.addWord("Jacket");
        dictionary.addWord("kitty");
        dictionary.addWord("Noodles");
        dictionary.addWord("Moon");
        dictionary.addWord("Queen");
        dictionary.addWord("Jeon");
       

        dictionary.printSet('A');
        dictionary.printSet('j');
        dictionary.printSet('q');
        dictionary.printAll();
    }
}
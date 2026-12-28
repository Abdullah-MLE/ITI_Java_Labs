import java.util.Set;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

class Dictionary {

    TreeMap<Character, TreeSet<String>> dictionary = new TreeMap<>();
    int size;

    Dictionary(){
        size=26;
        for(int i=0;i<size;i++){
          char key=(char)('A'+i);
          dictionary.put(key,new TreeSet<>());
        }
    }
  
    

      
    void addWord(String word){
    if(word==null | word.trim().isEmpty()){
        return ;
    }

    Character key=word.toUpperCase().charAt(0);
    dictionary.get(key).add(word); 
   }

   void printKeyWithValue(){
    for(Map.Entry<Character,TreeSet<String>> entry  :dictionary.entrySet()){
        Character key=entry.getKey();
        TreeSet<String> words=dictionary.get(key);
        System.out.println("\nKey : " +key);
        System.out.print("Value : " );
        for(String word:words){
              System.out.print(word+" " );
        }
          System.out.println("");
    }
   }

      void printKeyByGivenValue(Character key){
        TreeSet<String> words=dictionary.get(key);
        if(words==null){return;}
        System.out.println("\nKey : " +key);
        System.out.print("Value : " );
        for(String word:words){
              System.out.print(word+" " );
        }
        System.out.println("");
    
   }
    
};
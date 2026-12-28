import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/**
 * WordDictionary
 */
public class WordDictionary {
        Map<Character,TreeSet<String>> dictionary;
        WordDictionary(){
            dictionary=new TreeMap<>();
        }
        Boolean  add(String word){
            if (word == null || word.trim().isEmpty()) {
             return false;
                }
            char key = Character.toLowerCase(word.trim().charAt(0));

            // easy way 
            // if(!dictionary.containsKey(key)){
            //     dictionary.put(key, new TreeSet<String>(String.CASE_INSENSITIVE_ORDER) );
            // }
            // if(dictionary.get(key).contains(word)){
            //     return false;
            // }
            // dictionary.get(key).add(word);
            // return true;
            // with optimisation

               return  dictionary.computeIfAbsent(key,k-> new TreeSet<String>(String.CASE_INSENSITIVE_ORDER) ).add(word);
               
              
        }
        void  printLetter(char l){
            if(!dictionary.containsKey(l)){
                System.out.println("key : "+l+" is not found");
                return ;
            }
              TreeSet<String> words= dictionary.get(l);
              System.out.println("key letter:"+l);
              words.forEach(word->{
                 System.out.println(word);
              });
        }
         void  printAll(){
               dictionary.entrySet().forEach(c->{
                    System.out.println("key letter:"+c.getKey());
                    c.getValue().forEach(word->{
                         System.out.println(word);
                    });
               });
        }
        void  removeLetter(char l){
            dictionary.remove(l);
           
        }
        boolean  removeWord(String word ){
              if (word == null || word.trim().isEmpty()) {
             return false;
                }
            char key = Character.toLowerCase(word.trim().charAt(0));
            boolean result =dictionary.get(key).remove(word);
            if(dictionary.get(key).isEmpty()){
                dictionary.remove(key);
            }
             return result;
        }
        @Override
        public String toString() {
            return  dictionary.toString();
        }
    
}
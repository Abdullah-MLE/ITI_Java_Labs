/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.dictionary;
import java.util.*;
/**
 *
 * @author hassan
 */
public class Dictionary {
    
 private Map<Character, Collection<String>> words;

    public Dictionary() {

        words = new TreeMap<>();

        for (char ch = 'a'; ch <= 'z'; ch++) {
            words.put(ch, new TreeSet<>());
        }
    }
    
   public  void addWord(String word){
       if(word == null || word.isEmpty())
           return;
       
       word = word.toLowerCase();
       char firstChar = word.charAt(0);
       
       words.get(firstChar).add(word);
       
   }
   
   public void  printAll(){
       for(Map.Entry<Character, Collection<String>> entry: words.entrySet()){
           
           System.out.println(entry.getKey() + " : " + entry.getValue());
       
       }
   }
   
   public void printWords(char letter){
       letter = Character.toLowerCase(letter);
       
        Collection<String> collection = words.get(letter);
        
        System.out.println(letter + " : " + collection);
   
   }
    
    
    
    public static void main(String[] args) {
        Dictionary dictionary = new Dictionary();
        
        dictionary.addWord("apple");
        dictionary.addWord("application");
        dictionary.addWord("banana");
        dictionary.addWord("book");
        dictionary.addWord("cat");
        dictionary.addWord("car");
        dictionary.addWord("dog");
        
        dictionary.printAll();
        dictionary.printWords('a');
    }
}

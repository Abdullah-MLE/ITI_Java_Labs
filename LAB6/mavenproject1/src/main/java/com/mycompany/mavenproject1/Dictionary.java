/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author ahmed
 */
import java.util.*;

public class Dictionary {
    private final Map<Character, Collection<String>> dictionary = new TreeMap<>();

    public Dictionary() {
        for (char letter = 'a'; letter <= 'z'; letter++) {
            dictionary.put(letter, new TreeSet<>());
        }
    }

public boolean addWord(String word) {
    if (word == null || word.isBlank()) {
        return false;
    }
    word = word.trim();
    char firstLetter = Character.toLowerCase(word.charAt(0));
    Collection<String> words = dictionary.get(firstLetter);
    if (words == null) {
        return false;
    }
    return words.add(word);
}

    public void printDictionary() {
        dictionary.forEach((letter, words) -> {
            if (!words.isEmpty()) {
                System.out.println(letter + " " + words);
            }
        });
    }

    public void printWordsByLetter(char letter) {
        Collection<String> words = dictionary.get(Character.toLowerCase(letter));
        if (words == null) {
            System.out.println("Invalid : " + letter);
        } else if (words.isEmpty()) {
            System.out.println("No words : " + letter);
        } else {
            System.out.println(words);
        }
    }

    public static void main(String[] args) {
        Dictionary d = new Dictionary();

        
        System.out.println(d.addWord("!Ahmed")); 
        System.out.println(d.addWord("Ahmed")); 
        System.out.println(d.addWord(""));      
        System.out.println(d.addWord(null));    
        System.out.println(d.addWord("Apple"));  
        System.out.println(d.addWord("apple"));  
        d.printWordsByLetter('a');
        d.printWordsByLetter('C');
        d.printWordsByLetter('z'); 
        d.printWordsByLetter('#'); 
        d.printDictionary();
    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.collections;

/**
 *
 * @author lina
 */

import java.util.*;

public class Collections {

    private TreeMap<Character, TreeSet<String>> wordsMap;
    public Collections() {

        wordsMap = new TreeMap<>();

        for (char ch = 'a'; ch <= 'z'; ch++) {
            wordsMap.put(ch, new TreeSet<>());
        }
    }

    public void addWord(String word) {

        if (word == null || word.isBlank()) {
            System.out.println("Invalid word!");
            return;
        }

        word = word.toLowerCase();

        char firstLetter = word.charAt(0);

        if (firstLetter < 'a' || firstLetter > 'z') {
            System.out.println("Word must start with an English letter!");
            return;
        }

        wordsMap.get(firstLetter).add(word);
    }

public void printAllWords() {

    for (Map.Entry<Character, TreeSet<String>> entry : wordsMap.entrySet()) {

        if (!entry.getValue().isEmpty()) {

            System.out.println("Letter: " + entry.getKey());

            for (String word : entry.getValue()) {
                System.out.println("  - " + word);
            }
        }
    }
}

    public void printWordsByLetter(char letter) {

        letter = Character.toLowerCase(letter);

        if (!wordsMap.containsKey(letter)) {
            System.out.println("Invalid letter!");
            return;
        }

        System.out.println("Words starting with " + letter + ":");

        System.out.println(wordsMap.get(letter));
    }

 
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Collections dictionary = new Collections();

        while (true) {

            System.out.println("\n1. Add word");
            System.out.println("2. Print all words");
            System.out.println("3. Print words by letter");
            System.out.println("4. Exit");

            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter word: ");
                    String word = sc.nextLine();

                    dictionary.addWord(word);
                    break;

                case 2:
                    dictionary.printAllWords();
                    break;

                case 3:
                    System.out.print("Enter letter: ");
                    char letter = sc.nextLine().charAt(0);

                    dictionary.printWordsByLetter(letter);
                    break;

                case 4:
                    System.out.println("Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}


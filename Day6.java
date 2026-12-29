package Package;

import java.util.TreeMap;
import java.util.TreeSet;

public class Day6 {

    public static void main(String[] args) {
        Task1 task = new Task1();

        task.InsertInDict("Alyan");
        task.InsertInDict("alyan");
        task.InsertInDict("Ali");
        task.InsertInDict("leo");
        task.InsertInDict("lol");
        task.InsertInDict("mina");
        task.InsertInDict("mohamed");
        task.PrintAll();
        task.PrintByLetter('m');
    }
}

class Task1 {

    TreeMap<Character, TreeSet<String>> tm = new TreeMap<>();

    void InsertInDict(String word) {
        word = word.toLowerCase();
        char letter = word.charAt(0);
        if (!tm.containsKey(letter)) {
            tm.putIfAbsent(letter, new TreeSet<>());
            System.out.println("new letter added");
        }
        tm.get(letter).add(word);
        System.out.println("new word added");
    }

    void PrintAll() {
        tm.forEach((letter, set) -> System.out.print(set));
    }

    void PrintByLetter(char letter) {
        System.out.println(tm.get(letter));
    }
}

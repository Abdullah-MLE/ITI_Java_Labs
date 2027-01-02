package lab6;

class Main {
    public static void main(String[] args) {
        Dictionary dictionary = new Dictionary();

        dictionary.addWord("saturday");
        dictionary.addWord("  Monday");
        dictionary.addWord("Sunday");
        dictionary.addWord("tuesday   ");
        dictionary.addWord("FRIDAY");
        dictionary.addWord("  ");
        dictionary.addWord("ThursDay");
        dictionary.addWord("WedneSDay");
        String word = "WedneSDay";

        System.out.println("Found " + word + ": " + dictionary.findWord(word));

        dictionary.printCharacterWords('S');

        dictionary.printCharacterWords('Z');

        dictionary.printAllDictionary();
    }
}

public class main {
    public static void main(String[] args)  {
        WordDictionary myDictionary = new WordDictionary();
        myDictionary.add("karen");
        myDictionary.add("Andrew");
        myDictionary.add("Arwa");
        myDictionary.add("maria");
         myDictionary.add("Karen");
           myDictionary.add("evana");

        System.out.println(myDictionary);
        myDictionary.printLetter('k');
         myDictionary.removeLetter('a');
            myDictionary.removeWord("evana");
              myDictionary.printAll();
        myDictionary.printLetter('a');

        myDictionary.printAll();

    }
}

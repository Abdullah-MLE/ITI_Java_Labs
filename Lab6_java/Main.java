public class Main {
    public static void main(String args[]){
        WordDictionary WD=new WordDictionary();
        //  WD.printDictionary();
        try{
       WD.addWordInDictionary("");
        }catch(EmptyWordException  e){
        System.out.print(e.getMessage());
        }
         
        //  WD.printDictionary();
         WD.printWordsForGivenLetter('S');
    }
}

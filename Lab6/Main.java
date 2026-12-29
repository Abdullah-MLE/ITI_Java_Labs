import java.lang.String;

class Main{
    public static void main(String args[]){

        Dictionary d=new Dictionary();
        d.addWord( "apple");
        d.addWord( "Angry");
        d.addWord( "Banana");
        d.addWord( "bucket");
        d.PrintDictionary();
        d.PrintWordsofChar('B');
       d.removeWord("apple");
       d.PrintDictionary();
        // System.out.println(d);
    
    }
}
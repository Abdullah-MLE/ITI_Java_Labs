import java.util.StringTokenizer;
import java.util.Arrays;
class Occurrences{

   public static void main (String [] args){
    String scentence = "ITI develops people and ITI house of developers and ITI for people";

    String word =  "ITI";

    System.out.println(WordCounterIndexOf(word, scentence));
    System.out.println(WordCounterSplit(word, scentence));

    scentence = scentence.replace(word , "$");
    StringTokenizer st = new StringTokenizer (scentence , "$" );
    while(st.hasMoreTokens()){
        System.out.print(st.nextToken());
    }
    System.out.println("\n");

    String IP = "192.179.103";
    String [] arrIP = IP.split("\\.");

        System.out.println(Arrays.toString(arrIP));
    
   }

   public static int WordCounterIndexOf (String word, String scentence){
        int count = 0;
        int index = 0;

        while( (index = scentence.indexOf( word , index )) != -1){
            count++; 
            index = index + word.length();
        }
        return count;
   }

   public static int WordCounterSplit (String word, String scentence) {
        int count = 0;
        String [] arr = scentence.split(" ");

        for(int i = 0; i < arr.length; i ++){
            if(arr[i].equals(word)){
                count++;
            }
        }
        return count;
   }
}
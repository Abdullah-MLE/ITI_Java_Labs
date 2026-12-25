
import java.util.StringTokenizer;



public class Main {
        public static void main(String[] args) {
            String sentence =
                    "ITI develops people and ITI house of developers and ITI for people";

            String word = "ITI";

            int count = 0;
            String[] strs = sentence.split(" ");
            for(String str : strs){
                if(str.equals(word)){
                    count++;
                }
            }
            System.out.println(count);
            
            
            //using StringTokenizer
            StringTokenizer tokenizer = new StringTokenizer(sentence, word);
            while (tokenizer.hasMoreTokens()){
                System.out.println(tokenizer.nextToken());
            }
            //using split
            String[] st = sentence.split("ITI");
            for(String s :st){
                System.out.println(s);
            }
            String ipAddress = "198.168.1.1";
            String [] ip = ipAddress.split("\\.");
            for(String s : ip){
                System.out.println(s);
            }
        }


    }


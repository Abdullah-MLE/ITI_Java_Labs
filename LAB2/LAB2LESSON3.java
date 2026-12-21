import java.util.Arrays;
import java.util.StringTokenizer;


class LAB2LESSON3{
    public static  void main(String args[]){
    int count = wordCounter("ahmed ahmed hassan body body body","ahmed");//2   
    int count2 = wordCounter("ahmed ahmed hassan body body body","body");//3
    System.out.println(count);
    System.out.println(count2);
    String text = "ITI develops people and ITI house  of developers and ITI for people";
    StringTokenizer s1 = new StringTokenizer(text.replace("ITI", "\0"), "\0");

    while(s1.hasMoreTokens()){
        System.out.println(s1.nextToken());
    }
    StringTokenizer s2 = new StringTokenizer("192.168.1.1",".");
    while(s2.hasMoreTokens()){
        System.out.println(s2.nextToken());
    }

    }
    public static int wordCounter(String sentence, String word){
        int counter = 0;
        String[] splitedArr = sentence.split(" ");
        for(int i=0; i<splitedArr.length;i++){
            if(splitedArr[i].equals(word)){
                counter++;
            }
        }
        
        return counter;

    }
    public static int wordCounter2(String sentence, String word){
        int counter = 0;
        int index = 0;
        while((index = sentence.indexOf(word,index))!=-1){
            counter++;
            index = index + word.length();
        }
        return counter;
    }


   
}
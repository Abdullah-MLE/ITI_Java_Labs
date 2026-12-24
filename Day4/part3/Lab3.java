package part3;
// import java.util.*;

interface Better{
    boolean isBetter(String s1,String s2);
}
class StringUtils{

    public static  String betterString(String s1,String s2,Better better){
        if(better.isBetter(s1, s2)){
            return s1;
        }else{
            return s2;
        }
    }

}

public class Lab3 {
    public static void main(String[] args) {
        String string1="Helloooo";
        String string2="Hello";
        String longer=StringUtils.betterString(string1, string2, (s1,s2)->s1.length()>s2.length());
        String first=StringUtils.betterString(string1, string2, (s1,s2)->true);
        System.out.println(longer);
        System.out.println(first);
    }
}

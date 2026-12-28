
import java.util.function.*;

public class Lambda {
    

    public String betterString(String first, String second,BiFunction<String ,String ,Boolean> fun) {
       if(fun.apply(first,second)){
        return first;
       }
       return second;
    }

    public boolean allIsLetterFun(String s){
         return s.chars().allMatch(Character::isLetter);
    }

    
    public static void  main(String args[]){
      Lambda l=new Lambda();
     System.out.println( l.betterString("Hello", "Hi", (s1,s2)->s1.length()>s2.length()));
     System.out.println( l.betterString("Hello", "Hi", (s1,s2)->s1.endsWith("e")&&s2.endsWith("i")));
     System.out.println( l.betterString("Hello", "Hi", (s1,s2)->s1.charAt(0)=='H'&& s2.charAt(0)!='H'));
     System.out.println(l.allIsLetterFun("hello"));
     System.out.println(l.allIsLetterFun("hello123"));
       
    }
}

public class StringUtils {
    static String betteString (String s1,String s2 ,StringFun check){
        if(check.checkStrings(s1,s2)){
            return s1;

        }else{
            return s2;
        }

    }
    

    
}

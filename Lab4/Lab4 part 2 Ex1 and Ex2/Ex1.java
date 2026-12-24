
interface StringChecker {
    boolean check(String s1, String s2);
}
class StringUtil{
    public static String betteString(
        String s1,
        String s2,
        StringChecker checker){
            if(checker.check(s1, s2)){
                return s1;
            }else{
                return s2;
            }
        }
}
class Ex1 {

    public static void main(String args[]){
        String s1="Jerry";
        String s2="Helloo";
        String longer=StringUtil.betteString(s1, s2, (str1,str2)->str1.length()>str2.length());
        String first=StringUtil.betteString(s1, s2, (str1,str2)->true);    
        System.out.println(longer);
        System.out.println(first);
        
    }    
}

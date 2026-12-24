public class Test {
    public static void main(String[] args) {
        String string1 = "Mohamed";
        String string2 = "Ahmed";

        String longer = StringUtils.betterString(string1, string2,(s1, s2) -> s1.length() > s2.length());
        String longer2 = StringUtils.betterString(string1, string2,(s1, s2) -> s1.length() < s2.length());
        String s3="Test";
      

    }
      static boolean containsOnlyLetters(String s)  {
           for(int i=0;i<s.length();i++){
            if(Character.isLetter(s.charAt(i))){
                continue;
            } else return false;
        }
        return true;
      }
   
}
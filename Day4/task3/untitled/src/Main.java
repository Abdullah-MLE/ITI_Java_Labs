@FunctionalInterface
interface StringInterface {
    boolean isBetter(String s1 , String s2);
}

class StringUtils  {
     public static String betterString(String s1 , String s2 , StringInterface f) {
                return  f.isBetter(s1, s2)? s1:s2;
     }
}

class Main {
    public static void main(String args[]) {

 String string1 = "Ahmed";
 String string2 = "mohaned";
 String longer = StringUtils.betterString(string1, string2, (s1, s2) -> s1.length() > s2.length());
 String first = StringUtils.betterString(string1, string2, (s1, s2) -> true);


        System.out.println(longer);
        System.out.println(first);
    }


}
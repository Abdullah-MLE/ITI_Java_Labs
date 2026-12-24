package Exercise1;


interface BetterString {
    boolean isBetter(String s1, String s2);
}

class StringUtils{
    public static String betterString(String s1, String s2, BetterString condition){return condition.isBetter(s1, s2) ? s1 : s2;}
}
class Main {
    public static void main(String args[]){
        String a = "abcde";
        String b = "abcd";
        String longString = StringUtils.betterString(a, b, (s1, s2) -> s1.length() > s2.length());
        System.out.println(longString);
    }
}

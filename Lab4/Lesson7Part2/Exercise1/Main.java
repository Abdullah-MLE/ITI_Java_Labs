package Exercise1;

class Main {
    public static void main(String args[]){
        String a = "abcde";
        String b = "abcd";
        String longString = StringUtils.betterString(a, b, (s1, s2) -> s1.length() > s2.length());
        System.out.println(longString);
    }
}

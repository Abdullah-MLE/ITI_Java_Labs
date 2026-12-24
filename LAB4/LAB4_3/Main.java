interface Checker {
    boolean isBetter(String s1, String s2);
}

public class Main {
    static String betterString(String s1, String s2, Checker checker) {
        if (checker.isBetter(s1, s2)) {
            return s1;
        }
        return s2;
    }

    public static void main(String[] args) {
        String longer = betterString("JS", "JAVA", (s1, s2) -> s1.length() > s2.length());
        String first = betterString("Java", "JS", (s1, s2) -> true);

        System.out.println(longer);  
        System.out.println(first);   
    }
}
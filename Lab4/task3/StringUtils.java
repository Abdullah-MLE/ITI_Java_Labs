package task3;

@FunctionalInterface
interface StringChecker {
    boolean isBetter(String s1, String s2);
}

public class StringUtils {

    public static String betterString(
            String string1,
            String string2,
            StringChecker checker) {

        return checker.isBetter(string1, string2) ? string1 : string2;
    }
}

class Main {
    public static void main(String[] args) {

        String string1 = "John";
        String string2 = "Cristiano";

        String longer = StringUtils.betterString(
            string1,
            string2,
            (s1, s2) -> s1.length() > s2.length()
        );

        String first = StringUtils.betterString(
            string1,
            string2,
            (s1, s2) -> true
        );

        System.out.println(longer);
        System.out.println(first);
    }
}
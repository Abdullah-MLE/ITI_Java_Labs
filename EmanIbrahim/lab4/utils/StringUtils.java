package utils;

public class StringUtils {
    public static String betterString(String s1, String s2, IStringUtils is) {
        return is.isBetter(s1, s2) ? s1 : s2;
    }
}

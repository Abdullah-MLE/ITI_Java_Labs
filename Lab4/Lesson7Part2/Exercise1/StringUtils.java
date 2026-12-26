package Exercise1;

class StringUtils {
    public static String betterString(String s1, String s2, IBetterString condition){
        return condition.isBetterString(s1, s2) ? s1 : s2;
    }
}

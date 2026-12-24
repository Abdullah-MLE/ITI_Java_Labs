public class StringUtils {
    static String betterString(String s1, String s2, CheckTwoString condition){
        if (condition.test(s1, s2)) {
            return s1;
        } else {
            return s2;
        }
    }
    static boolean isAlphabet(String str) {
        for (int i = 0; i < str.length(); i++) {
            if (!Character.isLetter(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}

@FunctionalInterface
interface CheckTwoString{
    boolean test(String s1, String s2);
}
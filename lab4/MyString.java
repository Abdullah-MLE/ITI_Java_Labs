//Question 3 and 4
interface MyString {
    public abstract boolean betterString(String s1, String s2);
}

class StringUtils {
    public static String betterString(String s1, String s2, MyString condition) {
        if (condition.betterString(s1, s2)) {
            return s1;
        } else {
            return s2;
        }

    }

    static boolean isAlphabet(String s) {
        for (int i = 0; i < s.length(); i++) {
            if (!Character.isLetter(s.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}

package task4;

public class AlphabetCheck {
    public static boolean isOnlyAlphabets(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            if (!Character.isLetter(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isOnlyAlphabets("Java"));       // true
        System.out.println(isOnlyAlphabets("Java123"));    // false
        System.out.println(isOnlyAlphabets("Hello World")); // false
    }
}
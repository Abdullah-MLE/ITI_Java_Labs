public class Task4 {
    public static boolean containsOnlyAlphabets(String str) {

    for (int i = 0; i < str.length(); i++) {

        if (!Character.isLetter(str.charAt(i))) {
            return false;
        }
    }

    return true;
}

public static void main(String[] args) {

    System.out.println(containsOnlyAlphabets("Basel"));  // true
    System.out.println(containsOnlyAlphabets("Basel123")); // false
    System.out.println(containsOnlyAlphabets("Basel Ayman")); // false
}
}

import utils.CharacterUtils;
import utils.StringUtils;

public class lab4_2 {
    public static void main(String[] args) {
        String string1 = "lab";
        String string2 = "lab lab";

        String longer = StringUtils.betterString(string1, string2, (s1, s2) -> s1.length() > s2.length());
        String first = StringUtils.betterString(string1, string2, (s1, s2) -> true);

        System.out.println("longer string: " + longer + "/ first string: " + first);
        System.out.println("String has only letters: " + CharacterUtils.isOnlyLetters(string1));
        System.out.println("String has only letters: " + CharacterUtils.isOnlyLetters(string2));
    }
}

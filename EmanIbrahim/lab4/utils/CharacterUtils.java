package utils;

public class CharacterUtils {
    public static boolean isOnlyLetters(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        return str.chars().allMatch(Character::isLetter);
    }
}

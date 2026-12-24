@FunctionalInterface
interface IStringUtils {
	boolean isBetter(String s1, String s2);
}

class StringUtils {
	 static public String betterString(String s1, String s2, IStringUtils Is) {
		return Is.isBetter(s1, s2) ? s1 : s2;
	}
}

class CharacterUtils {
	public static boolean isOnlyLetters(String str) {
		if (str == null || str.isEmpty()) {
        	return false;
    	}
		return str.chars().allMatch(Character::isLetter);
	}
}

class lab4_2 {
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

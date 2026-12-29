package lambda;

import java.util.function.BiPredicate;

public class Main {
	public static String betterString(String s1, String s2, BiPredicate<String,String> t) {
		
		return t.test(s1, s2) ? s1: s2;
	}
	public static boolean isLetterOnly(String str){
		
			if (str.isEmpty()) {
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
		
		    String s1 = "hello test";
		    String s2 = "Hi";
		    String check = betterString(s1, s2, (a, b) -> a.length() > b.length());

		    System.out.println(check);
		    
	////////// 
		    String onlyChars = "onlyChars";
		    String charsWithNums = "only chars123";
		    
		    System.out.println(isLetterOnly(onlyChars));
		    System.out.println(isLetterOnly(charsWithNums));
		
		
	}
}

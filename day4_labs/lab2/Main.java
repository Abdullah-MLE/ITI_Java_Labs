@FunctionalInterface
interface StringCheck {
    boolean check(String s1, String s2);
}
interface StringOrAlpha {
    boolean hasOnlyAlphapete(String s1);
}

public class Main {

    public static void main(String[] args) {
        String str11 = "Soliman";
        String str22 = "Elsenotyyyy";


        StringCheck checker = (str1, str2) -> str1.length() > str2.length();


        String result = betterString(str11, str22, (str1, str2) -> str1.length() > str2.length());
        System.out.println(result);
        //-------------------------------------Lab Exercise2-------------------
        StringOrAlpha stChecker = (str)-> {
            for(int i = 0; i<str.length(); i++){
                if (!Character.isLetter(str.charAt(i) ) ){
                    return false;
                }
            }
            return true;
        };

        System.out.println(stChecker.hasOnlyAlphapete("Soliman"));
        System.out.println(stChecker.hasOnlyAlphapete("Soli15man"));

    }

    public static String betterString(String str1, String str2, StringCheck checker) {
        return checker.check(str1, str2) ? str1 : str2;
    }
}
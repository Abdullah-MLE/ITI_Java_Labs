import java.util.function.Function;
import java.util.regex.Pattern;

class Main {
    public static void main(String args[]){
        Function<String, Boolean> containsOnlyLetters = (str) -> Pattern.matches("[a-zA-Z]+", str);

        System.out.println(containsOnlyLetters.apply("Hello"));
        System.out.println(containsOnlyLetters.apply("Hello123"));
        System.out.println(containsOnlyLetters.apply("Hel2lo"));
        System.out.println(containsOnlyLetters.apply("He$llo"));
    }
}

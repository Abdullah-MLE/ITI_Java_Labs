import java.util.function.Function;

class Main {
    public static void main(String args[]){
        Function<String, Boolean> containsOnlyLetters = (str) ->{
            for(int i = 0; i < str.length(); i++){
                if(!Character.isLetter(str.charAt(i))) {return false;}
            }
            return true;
        };

        System.out.println(containsOnlyLetters.apply("Hello"));
        System.out.println(containsOnlyLetters.apply("Hello123"));
        System.out.println(containsOnlyLetters.apply("Hel2lo"));
        System.out.println(containsOnlyLetters.apply("He$llo"));
    }
}

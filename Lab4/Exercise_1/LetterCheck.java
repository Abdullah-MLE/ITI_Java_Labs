public class LetterCheck {
    static boolean onlyLetters(String str){
        if(str.isEmpty())
            return false;

        for(int i=0; i<str.length(); i++)
            if(!Character.isLetter(str.charAt(i)))
             return false;

        return true;
    }
    public static void main(String[] args) {
        System.out.println(onlyLetters("Aya"));
        System.out.println(onlyLetters("Ayaaa333"));
         
        String test = "Test123";
        boolean result = test.chars().allMatch(Character::isLetter);
        if(result)
            System.out.println("Your string contains letters only");
        else 
            System.out.println("Your doesnt contain only letters");
    }
}

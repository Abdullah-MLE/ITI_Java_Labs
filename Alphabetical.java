public class Alphabetical{
    static boolean isAlphabetic(String text) {
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if(!Character.isLetter(c)){
                return false;
            }
        }
        return true;


    }


    public static void main(String[]args){
        System.out.println(isAlphabetic("hell1o"));
        System.out.println(isAlphabetic("hello")); 
    }
}

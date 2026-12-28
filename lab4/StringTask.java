public class StringTask {
    public static boolean containsOnlyAlphabets(String str){
        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i); 
            if(!Character.isLetter(ch)){
                    return false;
            }
        }
        return true;
    }
     public static boolean containsOnlyAlphabets2(String str){
       return  str.chars().allMatch(Character::isLetter);
    }
     public static boolean containsOnlyAlphabets3(String str){
       return  str.matches("[a-zA-Z]+");
    }

    public static void main(String[] args) {
        // task 1
        String string1="Karen";
        String string2="Samuel";
        String longer = StringUtils.betteString(string1, string2, (s1,s2)->s1.length()>s2.length());
        String first = StringUtils.betteString(string1, string2, (s1,s2)->true);
        System.out.println("resuly of longer : "+longer);
        System.out.println("resuly of first : "+first);
        // task 2 
        boolean isContainsOnlyLetters1 = containsOnlyAlphabets("karen");
        boolean isContainsOnlyLetters2= containsOnlyAlphabets("$karen");
        System.out.println( " reult 1: "+isContainsOnlyLetters1+" result 2: "+isContainsOnlyLetters2);
        // task2  using method refrence + regex +array of shapes+
           boolean isContainsOnlyLetters12 = containsOnlyAlphabets2("karen");
        boolean isContainsOnlyLetters22= containsOnlyAlphabets2("$karen");
        System.out.println( " reult 1: "+isContainsOnlyLetters12+" result 2: "+isContainsOnlyLetters22);
        // regex
            boolean isContainsOnlyLetters13 = containsOnlyAlphabets3("karen");
        boolean isContainsOnlyLetters23= containsOnlyAlphabets3("$karen");
        System.out.println( " reult 1: "+isContainsOnlyLetters13+" result 2: "+isContainsOnlyLetters23);


    }
}
// reaearch invariant
//apply task2 using method refrence + regex (done)
//diffrence between strings and stringbuffer and string
//research how to solve the complex prblem
interface MyInterface {
    boolean test(String s1,String s2);
}




public class Strings {

    static String BetterString(String s1,String s2 , MyInterface m ){
        if(m.test(s1, s2)){
            return s1;
        }
        else{
            return s2;
        }
    }



    public static void main(String[] args) {
        String s1 = "hello";
        String s2 = "World";

        String S3 = BetterString(s1, s2, (s3,s4)-> s3.length() > s4.length());
        System.out.println(S3);

    }
}
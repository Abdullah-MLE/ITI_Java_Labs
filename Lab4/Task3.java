
import java.util.function.*;

class strUtils {

    public static String betterStr(String s1, String s2, BiPredicate<String, String> checker) {
        if (checker.test(s1, s2)) {
            return s1;
        }
        return s2;
    }

}

public class Task3 {

    public static void main(String[] args) {
        String s1 = "Hello";
        String s2 = "HelloWorld";

        String longer = strUtils.betterStr(s1, s2, (s3, s4) -> s3.length() > s4.length());
        String shorter = strUtils.betterStr(s1, s2, (s3, s4) -> s3.length() < s4.length());
        String first = strUtils.betterStr(s1, s2, (s3, s4) -> true);

        System.out.println("Longer: " + longer);
        System.out.println("Shorter: " + shorter);
        System.out.println("First: " + first);
    }
}

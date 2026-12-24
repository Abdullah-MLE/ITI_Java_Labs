package Exercise3;

public class StringUtils {
    public static String betterString(String s1, String s2 , StringFunction fun)
    {
        if(fun.IsBetter(s1,s2) == true)
            return s1;
        else
            return s2;
    }

    public static Boolean isOnlyAlphabets(String s)
    {
        return s.chars().allMatch(Character::isLetter);
    }

}

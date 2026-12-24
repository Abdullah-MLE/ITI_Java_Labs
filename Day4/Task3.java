
interface StringChecker {
  boolean check(String s1, String s2);
}

public class Task3 {
  public static String betterString(
      String s1,
      String s2,
      StringChecker checker) {
    if (checker.check(s1, s2))
      return s1;
    return s2;
  }

  public static void main(String[] args) {
    String string1 = "Basel";
    String string2 = "Marwan";
    String longer = betterString(
        string1,
        string2,
        (s1, s2) -> s1.length() > s2.length());
    String first = betterString(string1, string2, (s1, s2) -> true);

    System.out.println(longer);
    System.out.println(first);

  }
}

@FunctionalInterface
interface StringChecker {
  boolean check(String s1, String s2);
}

class StringUtils {
  public static String betterString(String s1, String s2, StringChecker condition) {
    if (condition.check(s1, s2)) {
      return s1;
    } else {
      return s2;
    }
  }
}

public class Main {
  public static void main(String args[]) {
    String s1 = "Rawan";
    String s2 = "Rawan Hany";

    String longer = StringUtils.betterString(s1, s2, (a, b) -> a.length() > b.length());
    System.out.println("Longer sentence is: " + longer);

    String shorter = StringUtils.betterString(s1, s2, (a, b) -> a.length() < b.length());
    System.out.println("Shorter sentence is: " + shorter);

    String first = StringUtils.betterString(s1, s2, (a, b) -> true);
    System.out.println("First sentence is: " + first);
  }
}
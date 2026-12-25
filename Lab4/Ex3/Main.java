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

  // ### Additional Task: implement it again without using functional interface
  public static String getLonger(String s1, String s2) {
    if (s1.length() > s2.length()) {
      return s1;
    } else {
      return s2;
    }
  }
  public static String getShorter(String s1, String s2) {
    if (s1.length() < s2.length()) {
      return s1;
    } else {
      return s2;
    }
  }
  public static String getFirst(String s1, String s2) {
    return s1;
  }
}

public class Main {
  public static void main(String args[]) {
    String s1 = "Rawan";
    String s2 = "Rawan Hany";

    System.out.println("-- using functional interface --");

    String longer = StringUtils.betterString(s1, s2, (a, b) -> a.length() > b.length());
    System.out.println("1- Longer sentence is: " + longer);

    String shorter = StringUtils.betterString(s1, s2, (a, b) -> a.length() < b.length());
    System.out.println("2- Shorter sentence is: " + shorter);

    String first = StringUtils.betterString(s1, s2, (a, b) -> true);
    System.out.println("3- First sentence is: " + first);

    System.out.println("=================================");
    System.out.println("-- without using functional interface --");

    // Test the additional task
    System.out.println("1- Longer sentence is: " + StringUtils.getLonger(s1, s2));
    System.out.println("2- Shorter sentence is: " + StringUtils.getShorter(s1, s2));
    System.out.println("3- First sentence is: " + StringUtils.getFirst(s1, s2));
  }
}
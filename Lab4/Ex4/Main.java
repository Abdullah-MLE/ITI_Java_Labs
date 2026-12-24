class Letters {
  public static boolean hasOnlyLetters(String str) {
    for (int i = 0; i < str.length(); i++) {
      if (!Character.isLetter(str.charAt(i))) {
        return false;
      }
    }
    return true;
  }
}

public class Main {
  public static void main(String args[]) {
    String test1 = "Rawan";
    System.out.println(Letters.hasOnlyLetters(test1));
    String test2 = "#028";
    System.out.println(Letters.hasOnlyLetters(test2));
    String test3 = "Ra#an";
    System.out.println(Letters.hasOnlyLetters(test3));
    String test4 = "Rawan@";
    System.out.println(Letters.hasOnlyLetters(test4));
    String test5 = "RAWAN";
    System.out.println(Letters.hasOnlyLetters(test5));
  }
}
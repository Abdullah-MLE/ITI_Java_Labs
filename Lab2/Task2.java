import java.util.*;
public class Task2 {
    public static void main(String[] args) {
        String sent = "ITI develops people and ITI house of developers and ITI for people";
        String word = "ITI";

        String[] parts = sent.split(" ");
        int count = 0;
        for (String p : parts) {
            if (p.equals(word)) {
                count++;
            }
        }
        System.out.println("Way 1: " + count);

        count = 0;
        int index = sent.indexOf(word);
        while (index != -1) {
            count++;
            index += word.length();
            index = sent.indexOf(word, index);
        }
        System.out.println("Way 2: " + count);

        System.out.println("---StringTokenizer---");
        String temp = sent.replace(word, "$");
        StringTokenizer st = new StringTokenizer(temp, "$");
        while (st.hasMoreTokens()) {
            String tokenized = st.nextToken().trim();
            System.out.println(tokenized);
        }

        System.out.println("---Split IP Address---");
        String ip = "192.168.1.1";
        String[] nums = ip.split("\\.");
        for (String n : nums) {
            System.out.println(n);
        }
    }
}
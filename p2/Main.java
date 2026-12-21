
import java.util.*;

public class Main {

    public static void main(String[] args) {

        String sentence ="iti develops people and iti house of developers and iti for people";

        String word = "iti";

        //Using indexOf()
        int count1 = 0;
        int index = 0;

        while ((index = sentence.indexOf(word, index)) != -1) {
            count1++;
            index += word.length();
        }

        System.out.println("IndexOf Count: " + count1);


        // Using split()
        int count2 = 0;

        String[] words = sentence.split(" ");

        for (int i = 0; i < words.length; i++) {
            if (words[i].equals(word)) {
                count2++;
            }
        }

        System.out.println("Split Count: " + count2);


        StringTokenizer st = new StringTokenizer(sentence, " ");

        System.out.println("\nTokens:");

        while (st.hasMoreTokens()) {
            System.out.println(st.nextToken());
        }


        String ip = "192.168.1.10";

        String[] parts = ip.split("\\.");

        System.out.println("\nIP Address Parts:");

        for (int i = 0; i < parts.length; i++) {
            System.out.println(parts[i]);
        }
    }
}

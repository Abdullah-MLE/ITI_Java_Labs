import java.util.StringTokenizer;

public class Stringtask {

    public static void main(String[] args) {

        String sentence = "ITI develops people and ITI house of developers and ITI for people my name Is john";
        String word = "ITI";

        // Way 1: Using indexOf()
        int count1 = 0;
        int index = 0;

        while ((index = sentence.indexOf(word, index)) != -1) {
            count1++;
            index += word.length();
        }

        System.out.println("Using indexOf(): " + count1);


        // Way 2: Using split()
        int count2 = sentence.split(word, -1).length - 1;

        System.out.println("Using split(): " + count2);


        // Way 3: Using StringTokenizer
       StringTokenizer tokenizer = new StringTokenizer(sentence.replace("ITI", "$"), "$");


        System.out.println("StringTokenizer:");

        while (tokenizer.hasMoreTokens()) {
            System.out.println(tokenizer.nextToken());
        }


        // Split an IP address
        String ip = "192.168.1.10";

        String[] parts = ip.split("\\.");

        System.out.println("IP Address parts:");

        for (String part : parts) {
            System.out.println(part);
        }
    }
}
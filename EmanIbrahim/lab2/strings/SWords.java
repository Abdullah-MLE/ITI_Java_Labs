package strings;

import java.util.StringTokenizer;

public class SWords {
    public SWords() {}

    public int countWordsBySplit(String sentence, String target) {
        if (sentence == null || target == null || sentence.isBlank() || target.isBlank()) {
            return 0;
        }
        int count = 0;
        String[] wordArr = sentence.trim().split("\\W+");
        for (String word : wordArr) {
            if (word.equalsIgnoreCase(target)) {
                count++;
            }
        }
        return count;
    }

    public int countWordsByIndex(String sentence, String target) {
        if (target == null || sentence == null || target.isEmpty() || sentence.isEmpty()) {
            return 0;
        }
        int count = 0;

        String lowerSentence = sentence.toLowerCase();
        String lowerTarget = target.toLowerCase();

        int index = lowerSentence.indexOf(lowerTarget);
        while (index != -1) {
            count++;
            index = lowerSentence.indexOf(lowerTarget, index + lowerTarget.length());
        }
        return count;
    }

    public void splitByTokenizer(String sentence, String spliter, String delim) {
        String replaced = sentence.replace(spliter, delim);
        StringTokenizer s = new StringTokenizer(replaced, delim);
        while (s.hasMoreTokens()) {
            System.out.print(" " + s.nextToken() + " ");
        }
        System.out.print("\n");
    }

    public String[] splitIP(String ip) {
        return ip.split("\\.");
    }
}

import math.Mcalculation;
import math.QEcalculation;
import strings.SWords;

public class lab2 {
    public static void main(String[] args) {
        String sentence = "ITI develops people and ITI house of developers and ITI for people itiITI!";
        String word = "ITI";
        String word1 = "and";
        String ip = "192.168.1.1";

        SWords wordObj = new SWords();

        // split method
        System.out.println("count of word: " + wordObj.countWordsBySplit(sentence, word));

        // index method not accurate
        System.out.println("count of apperance: " + wordObj.countWordsByIndex(sentence, word));
		
		// tokenizer
        wordObj.splitByTokenizer(sentence, word1, "~");
        String[] ipNumbers = wordObj.splitIP(ip);
		
		// tempreture
        Mcalculation calc = new Mcalculation();
        double fahrenheit = calc.calculate(25.0);
        System.out.println("Tempreture: " + fahrenheit + " F");

		// equation
        double[] numbers = {3, 2, 3};
        double[] numbers1 = {1, -5, 6};
        QEcalculation obj = new QEcalculation();
        double[] root = obj.apply(numbers1);
        if (root.length == 0) {
            System.out.println("no Root");
        } else {
            System.out.println("Root: " + root[0] + " " + root[1]);
        }
    }
}

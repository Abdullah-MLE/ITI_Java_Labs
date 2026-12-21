import java.util.StringTokenizer;
import java.util.function.Function;

class SWords {
	SWords() {}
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
		if (target.length() == 0 || sentence.length() == 0) {
			return 0;
		}
		int count = 0;
		
		sentence = sentence.toLowerCase();
		target = target.toLowerCase();
		
		int index = sentence.indexOf(target);;
		int sentenceLength = sentence.length();
		while (index != -1) {
			count++;
			index = sentence.indexOf(target, index + target.length());
		}
		return count;
	}
	
	public void splitByTokenizer(String sentence, String spliter, String delim) {
		sentence = sentence.replace(spliter, delim); 
		StringTokenizer s = new StringTokenizer(sentence, delim);
		while (s.hasMoreTokens()) {
			System.out.print(" " + s.nextToken() + " ");
		}
		System.out.print("\n");
	}
	
	public String[] splitIP(String ip) {
		return ip.split("\\.");
	}
}


class Mcalculation {
	public static Function<Double, Double> temperatureToggle = c -> (c * 1.8) + 32;
}

class QEcalculation implements Function<double[], double[]> {
	@Override
	public double[] apply(double[] input) {
		double a = input[0], b = input[1], c = input[2], x1, x2;
		
		if (a == 0 || ((b * b) - (4 * a * c)) < 0) {
			return new double[0];
		}
		
		x1 = ((-b) + (Math.sqrt((b*b) - 4 * a * c)))/(2 * a);
		x2 = ((-b) - (Math.sqrt((b*b) - 4 * a * c)))/(2 * a);
		double[] output = {x1, x2};
		return output;
	}
}

class lab2 {
	public static void main(String args[]) {
		String sentence = "ITI develops people and ITI house of developers and ITI for people itiITI!";
		String word = "ITI";
		String word1 = "and";
		String ip = "192.168.1.1";
		
		SWords wordObj = new SWords();
		
		// split method
		System.out.println("count of word: " + wordObj.countWordsBySplit(sentence, word));  
		
		// index method not accurate
		System.out.println("count of apperance: " + wordObj.countWordsByIndex(sentence, word));  
		
		wordObj.splitByTokenizer(sentence, word1, "~");
		String[] ipNumbers = wordObj.splitIP(ip);
		
		System.out.println("Tempreture: " + Mcalculation.temperatureToggle.apply(50.0) + " C");
		
		double[] numbers = {3,2,3};
		double[] numbers1 = {1,-5,6};
		QEcalculation obj = new QEcalculation();
		double[] root = obj.apply(numbers1);
		if (root.length == 0) System.out.println("no Root");
		else System.out.println("Root: " + root[0] + " " + root[1]);
	}
}

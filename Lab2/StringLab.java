import java.util.StringTokenizer;
import java.util.function.Function;

public class StringLab {
  public static void main(String[] args) {
  // first lab
  String sentence = "ITI develops people and ITI house of developers and ITI for people";
  String word = "ITI";
  String ip = "192.168.1.1";
  // number of occurrence
  // method 1
  int count1 = methodOne(word, sentence);
  System.out.println("Number of occurrence (method 1) : "+ count1);
  // method 2
  int count2 = methodTwo(word, sentence);
  System.out.println("Number of occurrence (method 2) : "+ count2);
  // tokenizers
  stringTokenizer(sentence);
  // split
  splitString(ip);
  // =============================
  // second lab
  TemperatureConverter converter = new TemperatureConverter();
  double result = converter.apply(25.0);
   System.out.println("==================");
   System.out.println("Fahrenheit: " + result);

  
  Quadratic q = new Quadratic();
  Double arr[] = {1.0, -5.0, 6.0};
  String result2 = q.apply(arr);
  System.out.println("Qudratic:" + result2);
    }
  // =============================
 
  public static int methodOne(String word, String sentence){
  int i = 0;
  int count = 0;
  while((i = sentence.indexOf(word, i)) != -1){
  count++;
  i += word.length();
  }
  return count;
  }
  
  public static int methodTwo(String word, String sentence){
  int count = 0;

  for(int i = 0; i < sentence.length() - word.length(); i++){
  if(sentence.substring(i, i + word.length()).equals(word)){
  count++;
  }
  }
  return count;
  }
  
  public static void stringTokenizer(String sentence){
  String newSentence = sentence.replace("ITI", "@");
  StringTokenizer str = new StringTokenizer(newSentence, "@");
  System.out.println("==================");
  while(str.hasMoreTokens()){
  System.out.println(str.nextToken());
  }
  }
  
  public static void splitString(String ip){
  String[] parts = ip.split("\\.");
  System.out.println("==================");
  System.out.println("ip: ");
  for(int i = 0; i < parts.length; i++){
    System.out.println(parts[i]);
  }
  }
}


class TemperatureConverter implements Function<Double, Double> {

    @Override
    public Double apply(Double celsius) {
        return (celsius * 9 / 5) + 32;
    }
}

class Quadratic implements Function<Double[], String>{
	@Override
	public String apply(Double arr[]){
		double a = arr[0];
		double b = arr[1];
		double c = arr[2];
		double d = b * b - 4 * a * c;
		if(d < 0) return "this is not a real number";

        	double x1 = (-b + Math.sqrt(d)) / (2 * a);
        	double x2 = (-b - Math.sqrt(d)) / (2 * a);

        	return "x1 = " + x1 + ", x2 = " + x2;
		
	}
}


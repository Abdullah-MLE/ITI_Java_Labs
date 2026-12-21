import java.util.StringTokenizer;
import java.util.function.Function;
class Main{
	public static void main(String args []){
		String sentence = "ITI develops people and ITI house of developers and ITI for people";
		String word = "ITI";
		
		int count1 =0;
		int count2 =0;
		String curr = "";
//Question 2
//first way
		for (int i =0; i<sentence.length(); i++){
			if(sentence.charAt(i) == ' '){
				if(curr.equals(word)){
					count1++;
				}
				curr = "";
			}
			else{
				curr+=sentence.charAt(i);
			}
		}
		System.out.println("way 1:"+count1);
		
		
		
//second way
		String []s = sentence.split(" ");
		
		for(String w : s){
			if(w.equals(word)){
				count2++;	
			}
		}
		System.out.println("way 2"+count2);
		
//Tokenizer Question
	System.out.println("question2 part 3");		
	String replcedsenctence = sentence.replace("ITI", "#");
	//System.out.println(replcedsenctence);
	StringTokenizer stoken = new StringTokenizer(replcedsenctence, "#");
	while(stoken.hasMoreTokens()){
		String w = stoken.nextToken();
		System.out.println(w);
	}
	
	
	
//Question 3
	System.out.println("Question 3");
	String ip= "192.168.1.1";
	String []strip= ip.split("\\.");
	for(String st : strip){
		System.out.println(st);
	}
	
//Question 4
Tempconverter temp = new Tempconverter();
double f = temp.apply(30.5);
System.out.println("converting temp from centigrade to fahrenheit: "+f);

//Question5
Quadratic q = new Quadratic();
Double arr[] = {1.0, -5.0, 6.0};
String result = q.apply(arr);
System.out.println("qudratic question:"+result);
	
	}
}

class Tempconverter implements Function<Double,Double>{
 	@Override
 	public Double apply(Double temp){
 		return (temp * 9 / 5) + 32;
 	}
}


//Question 5
class Quadratic implements Function<Double[], String>{
	@Override
	public String apply(Double arr[]){
		double a = arr[0];
		double b = arr[1];
		double c = arr[2];
		double d = b * b - 4 * a * c;
		if(d<0) return "not real number";

        	double x1 = (-b + Math.sqrt(d)) / (2 * a);
        	double x2 = (-b - Math.sqrt(d)) / (2 * a);

        	return "x1 = " + x1 + ", x2 = " + x2;
		
	}
}









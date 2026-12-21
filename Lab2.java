import java.util.StringTokenizer;
import java.util.function.Function;
class Temperature implements Function<Double,Double>{
@Override 
public Double apply(Double celsius){
return(celsius *9/5)+32;
}
}

class quadraticRoot implements Function<Double[], String>{
	@Override
	public String apply(Double numbers[]){
		double a = numbers[0];
		double b = numbers[1];
		double c = numbers[2];
		double d = b * b - 4 * a * c;
		if(d<0) return "this is not a real number";

        	double x1 = (-b + Math.sqrt(d)) / (2 * a);
        	double x2 = (-b - Math.sqrt(d)) / (2 * a);

        	return "x1 = " + x1 + ", x2 = " + x2;
		
	}
}


class Main{
	public static void main(String args[]){
	
//Question one

	String sentence="ITI develops people and ITI house of developers and ITI for people";
		 String target= "ITI";
		/*int count=0;
		 String current="";
		for (int i=0;i< sentence.length();i++){
			if(sentence.charAt(i)==' '){
				if(current.equals(target)){
					count++;
				}
				current="";
			}
			else{
				current+=sentence.charAt(i);
			}
	}
	System.out.println(count); */

// second way


	/*int counter=0;
	String words[]=sentence.split(" ");
	for(String word: words){
		if(word.equals(target)){
		counter++;
		}
	}
	 
System.out.println(counter); */




//Question two
String newSentence=sentence.replace("ITI","$");
StringTokenizer s=new StringTokenizer(newSentence, "$");
while(s.hasMoreTokens()){
String word=s.nextToken();
System.out.println(word);

}


//Question 3 
String ip="192.168.1.10";
String number[]=ip.split("\\.");
System.out.println("after splitting the ip address:");
for(String n:number){
System.out.println(n);
}


//Question 4
Temperature t=new Temperature();
System.out.println("after converting to fahrenheit: "+t.apply(60.8));


//Question 5 

quadraticRoot r = new quadraticRoot();
Double arr[] = {2.0, -4.0, -6.0};
String output = r.apply(arr);
System.out.println("qudratic question:"+output);

	}

}

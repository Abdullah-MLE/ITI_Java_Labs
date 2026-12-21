import  java.util.function.Function;
import java.util.StringTokenizer;
public class StrCount{

public int countWords(String text, String searchedWord){
  
  String [] tokens=text.split(" ");
	int count=0;
	for(String token :tokens){
		if(token.equals(searchedWord)){
			count++;
		}
	}

	return count;
}

public int countWords2ndWay(String text, String searchedWord){
  
  String [] tokens=text.split(" ");
	int count=0;
	for(String token :tokens){
	if(token.contains(searchedWord)){
			count++;
	}
	}
	return count;
}


public int countWordsTokenizer(String text, String searchedWord){
 
    StringTokenizer st=new  StringTokenizer (text," ");
	int count=0;
	while(st.hasMoreTokens()){
		String token =st.nextToken();
	if(token.equals(searchedWord)){
			count++;
	}
	}
	return count;
}

public String [] spliteIP(String ip){
 
  String [] splittedIP=ip.split("\\.");
	return splittedIP;
}

public static void main(String args[]){
 String text="ITI develops people and ITI house of developers and ITI for people";
 StrCount s=new StrCount();
 int count=s.countWords(text,"ITI");
  int count2=s.countWords2ndWay(text,"ITI");
  int count3=s.countWordsTokenizer(text,"ITI");
   String [] splitedIP=s.spliteIP("127.222.000.000");
System.out.println("First way : "+count);
System.out.println("Second way : "+count2);
System.out.println("Third way : "+count3);
for (String ipPart :splitedIP){
System.out.println("SplitedIP:  "+ipPart);
}


}}
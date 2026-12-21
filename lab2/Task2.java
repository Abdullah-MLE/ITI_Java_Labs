import java.util.StringTokenizer;
public class Task2 {
public static void main(String args[]){

int result=countTarget1("ITI develops people and ITI house of developers and ITI for people","ITI");
System.out.println("using way1:"+result);
int result2=countTarget2("ITI develops people and ITI house of developers and ITI for people","ITI");

System.out.println("using way2:"+result2);
int result3=countTargetTokenizer("ITI develops people and ITI house of developers and ITI for people","ITI");

System.out.println("using way tokenizer:"+result3);
String[] tokens =splitIP("192.168.1.10");
System.out.println("split Ip 192.168.1.10:");
for(String token :tokens){
System.out.println(token);
}
}
public static int countTarget1(String sent,String target){
String[] tokens = sent.split(" ");
int count=0;
for(String token :tokens){
if(token.equals(target)){
count++;
}
}
return count;
}
public static int countTarget2(String sent,String target){
int count=0;
while(sent.contains(target)){
sent = sent.replaceFirst(target," ");
count++;
}
return count;
}
public static int countTargetTokenizer(String sent,String target){
StringTokenizer st = new StringTokenizer(sent," ");
int count =0;
while (st.hasMoreTokens()) {
   String token = st.nextToken();

 if (token.equals(target)) {
     count++;
 }
}
 return count;
}
public static String[]  splitIP(String Ip){
	return Ip.split("\\.");
}
}
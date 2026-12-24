package ITI_Java_Labs;
import java.util.StringTokenizer;

class task1{

   public static void main(String args[] ){
   	
   	
   String sentence = "ITI develops people and ITI house of developers and ITI for people";
   String word = "ITI";
   
   int x = 0;
   int index = sentence.indexOf(word,x);
   int count = 0;
  
   while (index!=-1){
   
       count++;
       x = index + 1;
       
       index = sentence.indexOf(word,x);
       
   }
   System.out.println(word+ " occured "+count+" times ");
   
   String ss = sentence.replace("ITI","*");
   StringTokenizer token = new StringTokenizer(ss,"ITI");
   
   while(token.hasMoreTokens()){
   
       System.out.println(token.nextToken());
 
   }
   
   
   String ip = "192.168.1.10";
   String tok[] = ip.split("\\.");

	for(int i = 0; i < tok.length; i++) {
	    System.out.println(tok[i]);
	}
     
   }
}

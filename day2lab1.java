import java.util.StringTokenizer;

//task1
public class day2lab1
{
		
		static int NumOfOccurences(String text , String word){
			int count =0;
			String [] str = text.split(" ");
			
			for(int i = 0 ; i<str.length;i++){
				
				if(str[i].contains(word)){
				count+=1;
				}	
			}
			return count;			
		}
		
		static int NumOfOccurences2(String text , String word){
			int count =0;
			String [] str = text.split(" ");
			
			for(int i = 0 ; i<str.length;i++){
				
				if(str[i].equals(word)){
				count+=1;
				}	
			}
			return count;			
		}
		
		
		
		
		

		public static void main(String arg []){
			System.out.println(NumOfOccurences("hello hello world","hello"));
			System.out.println(NumOfOccurences2("hello hello world","hello"));
			//task2
			String str = "ITI develops people and ITI house of developers and ITI for people";
			str=str.replace("ITI","$");
			StringTokenizer st = new StringTokenizer(str ,"$");
			
			while(st.hasMoreTokens()){
				System.out.println(st.nextToken());
			}
			//task3
			String IP = "192.168.47.213";
			String [] ip = IP.split("\\.");
			for(String  i : ip ){
				System.out.println(i);
			}
		}
};

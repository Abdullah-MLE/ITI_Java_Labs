package ITI_Java_Labs;
import java.util.StringTokenizer;
class Ex1{

	public static void main(String args[]){
		String s="ITI develops people and ITI house of developers and ITI for people";
		String word="ITI";
		int count=0;
		int index=0;
		while((index=s.indexOf(word,index)) != -1){
			count++;
			index+=word.length()-1;
		}
		System.out.println(count);
		String arr1[]=s.split(" ");
		count=0;
		for(int i=0;i<arr1.length;i++){
			if(arr1[i].equals(word)){
				count++;
			}
		}
		System.out.println(count);
		count=0;
		StringTokenizer st=new StringTokenizer(s,"ITI");
		while(st.hasMoreTokens()){
			System.out.println(st.nextToken());
		}		
	}
}
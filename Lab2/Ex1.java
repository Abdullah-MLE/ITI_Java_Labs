package ITI_Java_Labs.Lab2;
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
		String s2 = s.replace("ITI","$");
		StringTokenizer st=new StringTokenizer(s2,"$");
		while(st.hasMoreTokens()){
			System.out.println(st.nextToken());
		}
        String s3="192.168.1.1";
        String arr4[]=s3.split("\\.");
        for(int i=0;i<arr4.length;i++){
            System.out.print(arr4[i]+" ");
        }
	}
}
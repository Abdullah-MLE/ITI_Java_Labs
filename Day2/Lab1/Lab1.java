import java.util.StringTokenizer;

/*
class Lab1{
	public static void main(String args[]){
		String words="ITI develops people and ITI house of developers and ITI for people";
		String target="ITI";
		int count=0;
		String[] arr=words.split(" ");
		for(int i=0;i<arr.length;i++){
			if(arr[i].equals(target)){
				count++;
			}
		}
		System.out.println(count);
	}
}
*/


/*
class Lab1{
	public static void main(String args[]){
		String words="ITI develops people and ITI house of developers and ITI for people";
		String target="ITI";
		int count=0;
		for(int i=0;i<=words.length()-target.length();i++){
			String sub = words.substring(i,i+target.length());
			if(sub.equals(target)){
				count++;
			}
		}
		System.out.println(count);
	}
}

*/


class Lab1{
	public static void main(String args[]){
		String words="ITI develops people and ITI house of developers and ITI for people";
		String target="ITI";
		words=words.replace("ITI","$");
		StringTokenizer st = new StringTokenizer(words, "$");
		while(st.hasMoreTokens()){
			System.out.println(st.nextElement());
		}
	}
}


/*
class Lab1{
	public static void main(String args[]){
		String ip="192.168.1.1";
		String[] arr=ip.split("\\.");
		for(String i :arr){
			System.out.println(i);
		}
	}
}
*/

import java.util.StringTokenizer;

class Main{
	public static void main(String args[]){
		String str = "ITI develops people and ITI house of developers and ITI for people";
		int count = 0;
		// method1
		// String[] occ = str.split(" ");
		// for(String word : occ){
		// 	if(word.equals("ITI")){
		// 		count++;
		// 		//System.out.println(word);
		// 	}
		// }
		// System.out.println(count);

		String[] occ = str.split("ITI ");
		System.out.println(occ.length);
		for(String word : occ){
			System.out.println(word);
		}
		
		// method2
		count = 0;
		int index = 0;
		while((index = str.indexOf("ITI")) != -1){
			count++;
			str = str.substring(index + 3);
		}
		System.out.println(count);
		
		// tokenizer
		str = "ITI develops people and ITI house of developers and ITI for people";
		str = str.replace("ITI", "\0");
		StringTokenizer st = new StringTokenizer(str, "\0");
		while(st.hasMoreTokens()){
			System.out.println(st.nextToken());
			//st.nextToken();
		}
		
		// split IP
		String ip = "192.168.1.1";
		String[] numbers = ip.split("\\.");
		for(String number : numbers){
			System.out.println(number);
		}
		
	}

}

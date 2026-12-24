import java.util.StringTokenizer;

class Task3{
	public static void main(String args[]){
		String txt = "ITI develops people and ITI house of developers and ITI and for people";
		String word = "ITI";
		
		int count = 0;
		int index = 0;

		while (index != -1) {
			count++;
			index += word.length();
			index = txt.indexOf(word, index);
		}
		
		System.out.println( "Method one of counting: " + count );
		
		//****************************************************************************************************************************************************
		
		int count2 = 0;
		String[] strArr = txt.split(" ");
		for(int i = 0 ; i < strArr.length ; i++){
			if(strArr[i].equals("ITI") ) count2++;
		}
		System.out.println("Method two of counting: " + count2 );
		
		//****************************************************************************************************************************************************

		String txt2 = txt.replace("ITI" , "$");
		StringTokenizer st = new StringTokenizer(txt2, "$");

		while (st.hasMoreTokens()) {
			System.out.println(st.nextToken());
		}
		
		String ip = "192.168.100.1";
		String[] ipArr = ip.split("\\.");
		for(int i = 0 ; i < ipArr.length ; i++){
			System.out.print( ipArr[i] + " " );

		}
		System.out.println();

		
	}
}
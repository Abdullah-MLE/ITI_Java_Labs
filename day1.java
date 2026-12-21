import java.util.Scanner;

public class day1{

	static void display(String text){
		System.out.println(text);
	}
	static void OneInput(int val){
		System.out.println(val);
	}
	static void TwoInputs(int num, String text){

		for(int i = 0 ; i<num ; i++){
			System.out.println(text);
		}
	}
	public static void main(String args[]){
	        Scanner s = new Scanner(System.in);
		System.out.println("enter the text you need to display");
		String str = s.nextLine();
		display(str);
		System.out.println("enter the number you want to display");
		int num1=s.nextInt();
		s.nextLine();
		OneInput(num1);
		System.out.println("enter the text and the number of its displays");
		String str2 =  s.nextLine();
		int num2=s.nextInt();
		TwoInputs(num2, str2);	
	}
};

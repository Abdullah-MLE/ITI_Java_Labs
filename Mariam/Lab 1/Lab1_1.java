import java.util.Scanner;

public class Lab1_1{


public static void main(String args []){
System.out.println("Hi, There!");
Scanner scanner=new Scanner(System.in);
String name=scanner.nextLine();
System.out.println(name);

String strName=args[0];
int num=Integer.parseInt (args[1]);
if(args.length<2){
	System.out.println("Please, Enter the rest or parameters !");
	return;
}

for(int i=0;i<num;i++){
	System.out.println(strName);
}
scanner.close();
}


}
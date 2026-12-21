import java.util.Scanner;


class Main {
    public static void main(String[] args) 


{
    
    
    

		System.out.println("Hello my name is John");
		
		
		
		
	if(args.length==0)
	{
		
		return ;
	}
	
			if (args[0].equals("1"))
	{
		
				System.out.println("You didint enter any parameter");
		


		System.out.println(args[0]);
	}



			if (Integer.parseInt( args[0] )<0)
	{

		System.out.println("Enter positive number ");
		

		return;

	}

for (int i =0;i < Integer.parseInt( args[0] );i++)
	
	{
		System.out.println(args[1]);
	}






}

}
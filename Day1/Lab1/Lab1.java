/*
class Lab1{
	public static void main(String args[]){
		System.out.println("Message");
	}
}
*/
/*
class Lab1{
	public static void main(String args[]){
	        if(args.length==0){
	              System.out.println("Please Enter inputs");
            	      return;
	        }
		System.out.println("Hello "+args[0]);
	}
}
*/


class Lab1{
	public static void main(String args[]){
		int num=0;
		if (args.length == 0) {
           	      System.out.println("Please Enter inputs");
            	      return;
                }
                if(args.length<2){
               	      System.out.println("You Should enter 2 arguments");
            	      return;
                }
		try{
	        	num=Integer.parseInt(args[0]);
	        }catch(NumberFormatException e){
	        	System.out.println("Please Enter Number");
	        }
		if(num<0){
			System.out.println("Please Enter Positive Number");
			return;
		}
		for(int i=0;i<num;i++)System.out.println(args[1]);
	}
}




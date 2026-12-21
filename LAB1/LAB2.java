public class LAB2 {
	
	public static void main(String args[]){
		
	
	if(args.length == 0){
		System.out.println("Hello");
	}else if ( args.length == 1 ){
		System.out.println(args[0]);
	}else{
		for ( int i =0; i< Integer.parseInt(args[0]);i++){
					System.out.println(args[1]);

		}
		
	}
	
	
	}

	
}
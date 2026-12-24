class lab1{
	public static void main(String args[]){
		
		// point 1
		//System.out.println("hello, from java");
		
		// point 2
		//if(args.length > 0){
		//	System.out.println(args[0]);
		//}
		
		// point 3
		//if(args.length == 2){
		//	System.out.println(args[0]);
		//	System.out.println(args[1]);
		//}
		//for(int i = 0; i < args.length; i++){
		//	System.out.println(args[i]);
		//}
		
		if(args.length == 2){
			try{
				int number = Integer.parseInt(args[0]);
				for(int i = 0; i < number; i++){
					System.out.println(args[1]);
				}
			} catch(Exception e){
				System.out.println("invalid number");
			}
		}
	}
}

public class Main {
    public static void main(String[] args) {

	
	System.out.println("Welcom !");
	if(args.length > 0){
		int num = Integer.parseInt(args[0]);
		String str = args[1];
        	for(int i = 0; i< num; i++){
        		System.out.println(str);
        	}
    	}
    }
}

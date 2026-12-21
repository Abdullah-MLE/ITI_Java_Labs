public class Task3{
public static void main(String [] args){
        System.out.println("Hello, karen!");
		int n=args.length;
		if(n<1){
		System.out.println("no args were sent ");
		}else{
			int num = Integer.parseInt(args[0]);
		for(int i=0;i<num;i++){
		System.out.println(args[1]);
		}
		}
		

}
}
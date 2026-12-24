package exceptions;

public class Main {
	public static void main(String[] args){
		MyClass1 c = new MyClass1();
		try {
		System.out.println(c.divide(1,1));
		System.out.println(c.sumWithoutZero(1, 1));
		System.out.println(c.tryCastToInt("hamada"));
		}catch(CustomException e){
			System.out.println(e.getMessage());
		}
	}
}

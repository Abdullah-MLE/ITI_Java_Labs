package exceptions;

public class MyClass1 {
	public int sumWithoutZero(int x , int y)  throws CustomException{
		if(x == 0 || y == 0) {throw new CustomException("sum on zero give you same value");}
		return x + y;
	}
	public int divide(int x , int y) throws CustomException{
		if(y == 0) {throw new CustomException("cannot divide by zero");}
		return x / y;
	}
	
	public int tryCastToInt(String num) throws CustomException{
		try {
			
			return Integer.parseInt(num);
		}catch(NumberFormatException e){
			 throw new CustomException("Invalid number format" + e);
			 //e.print stack trace
			 }
	}

}

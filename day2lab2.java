
import java.util.function.Function;

public class day2lab2{ 

	
	public interface conversion<T,R>
	{
		R convert(T temp);
		
	};
	
	static class CelToFahr implements conversion<Integer ,Integer >{
		
			public Integer convert(Integer cel){
				
				int fahrenheit = (cel* 9/5)+32; 
				return fahrenheit;
			}
	};
	
	
	public interface apply{
			void Roots(double a, double b, double c);
		
		
	};
	static class newclass implements apply{
		
			public void Roots(double a, double b, double c) {
					double x = (-b + Math.sqrt(b * b - 4 * a * c)) / (2 * a);
					double x1 = (-b - Math.sqrt(b * b - 4 * a * c)) / (2 * a);
					System.out.println(x);
					System.out.println(x1);
			}
	};
	
 	public static void main(String [] args){
		CelToFahr cf = new CelToFahr();
		System.out.println(cf.convert(25));
		
		newclass nc = new newclass();
		nc.Roots(1, -5, 6);
	}
};

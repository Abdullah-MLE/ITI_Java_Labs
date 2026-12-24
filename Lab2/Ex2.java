package ITI_Java_Labs.Lab2;
import java.util.Scanner;
import java.util.function.Function;
import java.lang.Math;

class Ex2{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the temperature in Celsius: ");
		double tempCel=sc.nextDouble();

		Function<Double, Double> celsiusToFahrenheit = new Function<Double, Double>(){
			@Override
			public Double apply(Double celsius){
			return (celsius * 9 / 5) + 32;
			}
		};

		double fahren = celsiusToFahrenheit.apply(tempCel);
		System.out.println("The temperature in Fahrenheit: "+fahren);

		System.out.print("Enter a: ");
		double a = sc.nextDouble();
		System.out.print("Enter b: ");
		double b = sc.nextDouble();
		System.out.print("Enter c: ");
		double c = sc.nextDouble();

		double arr2[]=new double[3];
		arr2[0]=a;
		arr2[1]=b;
		arr2[2]=c;

		Function<double[],String> quadratic = new Function<double[],String>(){
			@Override
			public String apply(double[] fin){
			double a1=fin[0];
			double b1=fin[1];
			double c1=fin[2];
			double disc = b1*b1 - 4*a1*c1;
			if(disc<0) return "No real roots";
			double x1 = (-b1 + Math.sqrt(disc))/(2*a1);
			double x2 = (-b1 - Math.sqrt(disc))/(2*a1);
			return "X1 : "+x1+"   X2 : "+x2; 
			}
		};

		String res=quadratic.apply(arr2);
		System.out.println(res);
		sc.close();
	}
}
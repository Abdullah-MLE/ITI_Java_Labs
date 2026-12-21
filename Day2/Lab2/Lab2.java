import java.util.function.*;

/*
class Lab2{
	public static void main(String args[]){
	        Temp<double,double> tmp=new TempImpl();
		double result=tmp.apply(15.0);
		System.out.println(result);
	}
	@FunctionalInterface
	public interface Temp<T,R>{
		R apply(T c);
	}
	static class TempImpl implements Temp<double, double> {
	    @Override
	    public double apply(double c) {
		return (c * 9 / 5) + 32;
	    }
	}
}

*/


class Lab2{
	public static void main(String args[]){
		Quadratic q=new Quad();
		double[] result=q.Calc(1,5,6);   
		System.out.println(result[0]);
		System.out.println(result[1]);
	}
	@FunctionalInterface
	public interface Quadratic{
		public double[] Calc(double a,double b,double c);
	}
	static class Quad implements Quadratic {
	    @Override
	    public double[] Calc(double a,double b,double c) {
		double res=b*b-4*a*c;
		double r1=(-b+Math.sqrt(res))/(2*a);
		double r2=(-b-Math.sqrt(res))/(2*a);
		return new double[] {r1,r2};
	    }
	}
}

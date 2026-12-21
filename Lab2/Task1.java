import java.util.function.*;

public class Task1 {
	public static class celToFeh implements Function <Double, Double> {
		@Override
		public Double apply(Double temp) {
			return temp * (9.0/5.0) + 32.0;
		}
	}
	
	public static class root implements Function <double[], double[]> {
		@Override
		public double[] apply(double[] params) {
			double a = params[0];
			double b = params[1];
			double c = params[2];
			if (a==0) return null;
			double x = b*b - 4*a*c;
			if (x < 0) return null;
			double underRoot = Math.sqrt(x);
			double res1 = (-b+underRoot)/(2*a);
			double res2 = (-b-underRoot)/(2*a);
			return new double[] {res1, res2};
		}
	}
	
	public static void main(String Args[]) {
		Function <Double, Double> conv = new celToFeh();
		System.out.println("celToFeh="+conv.apply(20.1));
		
		if (Args.length != 3) { 
			System.out.println("Enter only 3 args");
			return;
		}
		double a = Double.parseDouble(Args[0]);
        double b = Double.parseDouble(Args[1]);
        double c = Double.parseDouble(Args[2]);
		Function <double[], double[]> sqroot = new root();
		double[] res = sqroot.apply(new double[] {a,b,c});
		System.out.println("root1="+res[0]+" root2="+res[1]);
	}
}
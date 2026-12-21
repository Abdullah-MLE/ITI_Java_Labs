import java.util.function.*;


// point 1
class DegreeConversion implements Function<Double, Double> {
	@Override
	public Double apply(Double degree){
		return (degree * 1.8) + 32;
	}

}

// point 2
class GetRoots implements Function<double[], String> {

	@Override
	public String apply(double[] abc){
		Double a = abc[0];
		Double b = abc[1];
		Double c = abc[2];
		double disc = b * b - 4 * a * c;
		if(disc < 0) return "It is not a real number";
		double x1 = (-b + Math.sqrt(disc)) / (2 * a);
		double x2 = (-b - Math.sqrt(disc)) / (2 * a);
		return "root1: " + x1 + ", root2: " + x2;
	}
	

}

class Main{
	
	public static void main(String args[]){
		// point 1
		Function<Double, Double> dg = new DegreeConversion();
		System.out.println(dg.apply(37.5));
		
		// point 2
		Function<double[], String> roots = new GetRoots();
		System.out.println(roots.apply(new double[]{1, -5, 6}));
	}

}

import java.util.function.Function;

class Main{
	public static void main(String args[]){

		// point 1
		Function<Double, Double> getDegree = new DegreeConversion();
		System.out.println(getDegree.apply(37.5));

		// using lambda expression
		// Function<Double, Double> degreeConversion = (degree) -> (degree * 1.8) + 32;
		// System.out.println(degreeConversion.apply(37.5));
		
		// point 2
		Function<QuadraticCoefficients, String> getRoots = new QuadraticRoots();
		System.out.println(getRoots.apply(new QuadraticCoefficients(1, -5, 6)));

		// using lambda expression
		// Function<QuadraticCoefficients, String> getRoots = (coeff) -> {
		// 	double a = coeff.getA();
		// 	double b = coeff.getB();
		// 	double c = coeff.getC();
		// 	double disc = b * b - (4 * a * c);
		// 	if(disc < 0) return "it has no real roots";
		// 	double root1 = -b + Math.sqrt(disc) / (2 * a);
		// 	double root2 = -b - Math.sqrt(disc) / (2 * a);
		// 	return "root1: " + root1 + ", root2: " + root2;
		// };
		// System.out.println(getRoots.apply(new QuadraticCoefficients(1, -5, 6)));
	}

}

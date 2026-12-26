import java.util.function.Function;

class QuadraticRoots implements Function<QuadraticCoefficients, String> {
	// ax2 + bx + c --- > roots, 
	@Override
	public String apply(QuadraticCoefficients coefficients){
		Double a = coefficients.getA();
		Double b = coefficients.getB();
		Double c = coefficients.getC();
		double disc = b * b - 4 * a * c;
		if(disc < 0) return "It is not a real number";
		double x1 = (-b + Math.sqrt(disc)) / (2 * a);
		double x2 = (-b - Math.sqrt(disc)) / (2 * a);
		return "root1: " + x1 + ", root2: " + x2;
	}
}
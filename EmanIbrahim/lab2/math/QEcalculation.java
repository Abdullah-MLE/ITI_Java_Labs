package math;

import java.util.function.Function;

public class QEcalculation implements Function<double[], double[]> {
    @Override
    public double[] apply(double[] input) {
        double a = input[0], b = input[1], c = input[2];
        double discriminant = (b * b) - (4 * a * c);

        if (a == 0 || discriminant < 0) {
            return new double[0];
        }

        double x1 = ((-b) + Math.sqrt(discriminant)) / (2 * a);
        double x2 = ((-b) - Math.sqrt(discriminant)) / (2 * a);
        return new double[]{x1, x2};
    }
}

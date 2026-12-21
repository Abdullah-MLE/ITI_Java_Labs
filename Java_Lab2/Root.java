import java.util.function.Function;
import java.util.function.BiFunction;
import java.util.function.Consumer;

public class Root {

    static public void main(String args[]) {

        Function<double[], Double> d = t -> {
            double a_i = t[0];
            double b_i = t[1];
            double c_i = t[2];

            return b_i * b_i - 4 * a_i * c_i;
        };

        BiFunction<double[], Double, double[]> root = (tR, discriminant) -> {

            double a = tR[0];
            double b = tR[1];

            double[] res = new double[2];

            res[0] = (-b + Math.sqrt(discriminant)) / (2 * a);
            res[1] = (-b - Math.sqrt(discriminant)) / (2 * a);

            return res;
        };

        Consumer<double[]> printRoots = t -> {
            System.out.println("The first root: " + t[0]);
            System.out.println("The second root: " + t[1]);
        };
    }
}
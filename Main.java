import java.util.function.Function;

public class Main {
    public static void main(String[] args) {
        Function<Double, Double> convert = new Function<Double, Double>() {
            @Override
            public Double apply(Double c) {
                return (c * 1.8) + 32;
            }
        };

        System.out.println(convert.apply(0.0));

        Function<double[], String> quadratic = new Function<double[], String>() {
            @Override
            public String apply(double[] fin) {
                double a = fin[0];
                double b = fin[1];
                double c = fin[2];
                double d = (b * b) - (4 * a * c);
                if (a == 0) {
                    return "Invalid equation";
                }
                if (d < 0) {
                    return "No roots";
                }

                double x1 = (-b + Math.sqrt(d))/(2 * a);
                double x2 = (-b - Math.sqrt(d))/(2 * a);
                return "root 1 = " + x1 + ", root 2 = " + x2;
            }
        };

        double[] co_of = {3, -20, 8};
        System.out.println(quadratic.apply(co_of));
    }
}
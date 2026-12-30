import java.util.function.Function;

class Temperature implements Function<Double, Double> {

    @Override
    public Double apply(Double c) {
        return (c * (9.0 / 5)) + 32;
    }
}

class Quadratic implements Function<int[], Double[]> {

    @Override
    public Double[] apply(int[] input) {

        double a = input[0];
        double b = input[1];
        double c = input[2];

        double delta = (b * b) - (4 * a * c);

        if (a == 0 || delta < 0) {
            return null;
        }

        Double[] roots = new Double[2];

        roots[0] = (-b + Math.sqrt(delta)) / (2 * a);
        roots[1] = (-b - Math.sqrt(delta)) / (2 * a);

        return roots;
    }
}

public class Main {

    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("Choose an operation:");
            System.out.println("1 - Temperature conversion");
            System.out.println("2 - Quadratic equation");
            return;
        }

        int choice = Integer.parseInt(args[0]);

        if (choice == 1) {

            if (args.length != 2) {
                System.out.println("Usage: java Main 1 <celsius>");
                return;
            }

            Function<Double, Double> temperature = new Temperature();

            double celsius = Double.parseDouble(args[1]);

            System.out.println("Fahrenheit: " + temperature.apply(celsius));

        } else if (choice == 2) {

            if (args.length != 4) {
                System.out.println("Usage: java Main 2 <a> <b> <c>");
                return;
            }

            Function<int[], Double[]> quadratic = new Quadratic();

            int[] coefficients = {
                Integer.parseInt(args[1]),
                Integer.parseInt(args[2]),
                Integer.parseInt(args[3])
            };

            Double[] roots = quadratic.apply(coefficients);

            if (roots == null) {
                System.out.println("Invalid equation or no real roots.");
            } else {
                System.out.println("First root: " + roots[0]);
                System.out.println("Second root: " + roots[1]);
            }

        } else {
            System.out.println("Invalid choice. Enter 1 or 2.");
        }
    }
}
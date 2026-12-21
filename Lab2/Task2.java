import java.util.function.Function;


class Task2{


public static void main (String args[]){

  Function<Double, Double> convert = new Function<Double, Double>() {

                @Override
                public Double apply(Double celsius) {
                    return (celsius * 9 / 5) + 32;
                }
            };
            double fahrenheit = convert.apply(19.0);
            System.out.println("Fahrenheit: " + fahrenheit);
            
            
            
            
            Function<double[], double[]> quadratic =
            new Function<double[], double[]>() {

                @Override
                public double[] apply(double[] values) {

                    double a = values[0];
                    double b = values[1];
                    double c = values[2];

                    if (a == 0) {
                        throw new IllegalArgumentException(
                            "a can not be zero"
                        );
                    }

                    double D = b * b - 4 * a * c;

                    if (D < 0) {
                        throw new IllegalArgumentException(
                            "No real roots"
                        );
                    }

                    double x1 = (-b + Math.sqrt(D)) / (2 * a);
                    double x2 = (-b - Math.sqrt(D)) / (2 * a);

                    return new double[]{x1, x2};
                }
            };

}

}



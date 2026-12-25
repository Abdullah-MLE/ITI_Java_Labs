import java.util.function.Function;



public class Main {
    public static void main(String[] args) {
        //Q1
        Function<Double, Double> convert = (Double degree) -> degree*(9.0/5)+32;
       double res =  convert.apply(35.0);
       System.out.println(res);
    //---------------------------
        Function<double[], Double[]> getRoot = (values) -> {

            double a = values[0];
            double b = values[1];
            double c = values[2];

            Double arr[] = new Double[2];

            arr[0] = ((b * -1) + Math.sqrt(b * b - 4 * a * c)) / (2 * a);

            arr[1] = ((b * -1) - Math.sqrt(b * b - 4 * a * c)) / (2 * a);

            return arr;
        };
        Double[] roots = getRoot.apply(new double[]{1, -5, 6});

        System.out.println("Root 1: " + roots[0]);
        System.out.println("Root 2: " + roots[1]);
    }
}
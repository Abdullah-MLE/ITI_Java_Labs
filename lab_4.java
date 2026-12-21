import java.util.function.Function;

public class Test{
public static void main (String [] args){

Function<Double, Double> convert =new  Function<Double, Double>(){
@Override
public Double apply(double c){
return (c*(9/5))+32;
}

}
    Function<double[], Double> root1 = new Function<double[], Double>() {

            @Override
            public Double apply(double[] values) {

                double a = values[0];
                double b = values[1];
                double c = values[2];

                double d = (b * b) - (4 * a * c);

                return (-b + Math.sqrt(d)) / (2 * a);
            }
        };



  Function<double[], Double> root2 = new Function<double[], Double>() {

            @Override
            public Double apply(double[] values) {

                double a = values[0];
                double b = values[1];
                double c = values[2];

                double d = (b * b) - (4 * a * c);

                return (-b - Math.sqrt(d)) / (2 * a);
            }
        };


        double[] equation = {1, -5, 6};

        System.out.println("Root 1 = " + root1.apply(equation));
        System.out.println("Root 2 = " + root2.apply(equation));
}
}




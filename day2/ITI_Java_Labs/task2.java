package ITI_Java_Labs;
import java.util.function.Function;
class task2{
  
  public static void main(String args[]){
  
       Function<Double, Double> convert = new Function<Double, Double>() {

            @Override
            public Double apply(Double c) {
                return (c * 9 / 5) + 32;
            }
        };

        double result = convert.apply(25.0);

        System.out.println(result);
        
        
        
        Function<double[], double[]> calculateRoots = new Function<double[], double[]>() {

            @Override
            public double[] apply(double[] values) {

                double a = values[0];
                double b = values[1];
                double c = values[2];

                double d = b * b - 4 * a * c;
		
		if(d<0) return null;
		
                double x1 = (-b + Math.sqrt(d)) / (2 * a);
                double x2 = (-b - Math.sqrt(d)) / (2 * a);

                return new double[]{x1, x2};
            }
        };

        double[] roots = calculateRoots.apply(new double[]{1, -5, 6});

        System.out.println("Root 1: " + roots[0]);
        System.out.println("Root 2: " + roots[1]);
  } 
  
  
  }






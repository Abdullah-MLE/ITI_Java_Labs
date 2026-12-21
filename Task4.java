import java.util.function.Function;
class Task4{
	public static void main(String args[]){
		
		Function<Double, Double> convert = new Function<Double, Double>() {

            @Override
            public Double apply(Double c) {
                return (c * 9 / 5) + 32;
            }

        };
	   
		double f = convert.apply(37.5);

        System.out.println(f);
		
		//****************************************************************************************************************************************************
		
		Function<Double[], Double[]> roots = new Function<Double[], Double[]>() {

			@Override
			public Double[] apply(Double[] values) {
				double a = values[0], b = values[1], c = values[2];

				double delta = (b * b) - (4 * a * c);

				double x1 = (-b + Math.sqrt(delta)) / (2 * a);
				double x2 = (-b - Math.sqrt(delta)) / (2 * a);

				Double[] arrD = {x1, x2};

				return arrD;
			}
		};

		Double[] result = roots.apply(new Double[]{2.0, -5.0, 6.0});

		System.out.println("Root 1: " + result[0]);
		System.out.println("Root 2: " + result[1]);
		
		
	}
}
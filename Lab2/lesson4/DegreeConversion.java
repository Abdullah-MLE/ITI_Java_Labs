import java.util.function.Function;

class DegreeConversion implements Function<Double, Double> {
	@Override
	public Double apply(Double degree){
		return (degree * 1.8) + 32;
	}

}
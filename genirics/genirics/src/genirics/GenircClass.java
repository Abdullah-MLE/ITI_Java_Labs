package genirics;

public class GenircClass<T> {
	T real;
	T img;
	
	GenircClass(T real , T img){
		this.real = real;
		this.img = img;

	}
	
    public <U extends Number> GenircClass<Double> add(GenircClass<U> other) {

        double r = ((Number) this.real).doubleValue() + other.real.doubleValue();

        double i = ((Number) this.img).doubleValue() + other.img.doubleValue();

        return new GenircClass<>(r, i);
    }
    
    public <U extends Number>  GenircClass<Double> mult(GenircClass<U> other) {
    	
        double r = ((Number) this.real).doubleValue() * other.real.doubleValue();

        double i = ((Number) this.img).doubleValue() * other.img.doubleValue();

        return new GenircClass<>(r, i);
    }
    

    public void display() {
        System.out.println(real + " + " + img + "i");
    }
}

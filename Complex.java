public class Complex<T extends Number> {

    private T real;
    private T img;

    public Complex(T real, T img) {
        this.real = real;
        this.img = img;
    }

    public Complex<Double> Add(Complex<T> other){
        double r = real.doubleValue()+other.real.doubleValue();
        double i = img.doubleValue()+other.img.doubleValue();
        return new Complex<>(r,i);  
    }
    public Complex<Double> Subtract(Complex<T> other){
        double r = real.doubleValue()-other.real.doubleValue();
        double i = img.doubleValue()-other.img.doubleValue();
        return new Complex<>(r,i);  
    }
    
    public String toString() {
        return real + " + " + img + "i";
    }

    public static void main(String[] args) {
        Complex<Integer> c1 = new Complex<>(3, 2);
        Complex<Integer> c2 = new Complex<>(4, 6);
        System.out.println(c1.Add(c2));
        System.out.println(c1.Subtract(c2));
    }
}
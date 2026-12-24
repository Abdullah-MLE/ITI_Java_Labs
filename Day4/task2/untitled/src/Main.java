class Complex<T extends Number> {
    private T real;
    private T img;

    Complex(T real, T img) {
        this.real = real;
        this.img = img;
    }

    public Complex<Double> add(Complex<T> c) {
        return new Complex<>(
                real.doubleValue() + c.real.doubleValue(),
                img.doubleValue() + c.img.doubleValue());
    }

    public void print() {
        System.out.print(real + " + " + img + "i");
    }
}
public class Main {
    public static void main(String[] args) {
        Complex <Integer> c1 = new Complex<Integer>(5,10);
        Complex <Integer> c2 = new Complex<Integer>(1,1);
        Complex <Double> c3 ;
       c3 =  c1.add(c2);
        c3.print();

    }
}
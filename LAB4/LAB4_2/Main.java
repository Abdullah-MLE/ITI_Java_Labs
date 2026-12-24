class Complex<T extends Number> {
    private T real;
    private T img;

    public Complex(T real, T img) {
        this.real = real;
        this.img = img;
    }

    public T getReal() {
        return real;
    }

    public T getImg() {
        return img;
    }

    public String toString() {
        return real + " + " + img + "i";
    }

    public static <T extends Number, U extends Number> Complex<Double> add(Complex<T> c1, Complex<U> c2) {
        return new Complex<>(
            c1.getReal().doubleValue() + c2.getReal().doubleValue(),
            c1.getImg().doubleValue() + c2.getImg().doubleValue());
    }

    public static <T extends Number, U extends Number> Complex<Double> sub(Complex<T> c1, Complex<U> c2) {
        return new Complex<>(
            c1.getReal().doubleValue() - c2.getReal().doubleValue(),
            c1.getImg().doubleValue() - c2.getImg().doubleValue());
    }
}

public class Main {
    public static void main(String[] args) {
        Complex<Integer> a = new Complex<>(3, 4);
        Complex<Double> b = new Complex<>(1.5, 2.0);

        System.out.println(Complex.add(a, b));  
        System.out.println(Complex.sub(a, b));  
    }
}

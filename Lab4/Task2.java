
class Complex<T extends Number> {

    private final T real;
    private final T img;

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

    @Override
    public String toString() {
        double i = img.doubleValue();
        if (i < 0) {
            return real + " - " + Math.abs(i) + "i";
        }

        return real + " + " + img + "i";
    }
}

public class Task2 {

    public static <T extends Number> Complex<Double> sum(Complex<T> c1, Complex<T> c2) {
        double real = c1.getReal().doubleValue() + c2.getReal().doubleValue();
        double img = c1.getImg().doubleValue() + c2.getImg().doubleValue();
        return new Complex<>(real, img);
    }

    public static <T extends Number> Complex<Double> sub(Complex<T> c1, Complex<T> c2) {
        double real = c1.getReal().doubleValue() - c2.getReal().doubleValue();
        double img = c1.getImg().doubleValue() - c2.getImg().doubleValue();
        return new Complex<>(real, img);
    }

    public static void main(String[] args) {
        Complex<Integer> c1 = new Complex<>(5, 15);
        Complex<Integer> c2 = new Complex<>(1, 10);

        System.out.println(c1);
        System.out.println(c2);
        System.out.println(sum(c1, c2));
        System.out.println(sub(c1, c2));
    }
}

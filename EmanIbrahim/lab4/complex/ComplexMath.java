package complex;

public class ComplexMath {
    public static <T extends Number, U extends Number> Complex<Double> complexAddition(
            Complex<T> c1, Complex<U> c2) {
        double real = c1.getReal() + c2.getReal();
        double img = c1.getImg() + c2.getImg();
        return new Complex<>(real, img);
    }

    public static <T extends Number, U extends Number> Complex<Double> complexMultiplication(
            Complex<T> c1, Complex<U> c2) {
        double real = c1.getReal() * c2.getReal() - c1.getImg() * c2.getImg();
        double img = c1.getReal() * c2.getImg() + c1.getImg() * c2.getReal();
        return new Complex<>(real, img);
    }
}

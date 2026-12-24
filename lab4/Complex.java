//Question 2
class Complex<T> {
    T real;
    T img;

    void setReal(T r) {
        real = r;
    }

    void setImg(T i) {
        img = i;
    }

    T getReal() {
        return real;
    }

    T getImg() {
        return img;
    }

    public static <T extends Number, U extends Number> Complex<Double> add(Complex<T> a, Complex<U> b) {
        Complex<Double> c = new Complex<>();
        c.real = a.real.doubleValue() + b.real.doubleValue();
        c.img = a.img.doubleValue() + b.img.doubleValue();
        return c;
    }

    public static <T extends Number, U extends Number> Complex<Double> subtract(Complex<T> a, Complex<U> b) {
        Complex<Double> c = new Complex<>();
        c.real = a.real.doubleValue() - b.real.doubleValue();
        c.img = a.img.doubleValue() - b.img.doubleValue();
        return c;
    }

}

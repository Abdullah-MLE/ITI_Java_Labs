package complex;

public class Complex<T extends Number> {
    private final T real;
    private final T img;

    public Complex(T r, T i) {
        this.real = r;
        this.img = i;
    }

    public double getReal() {
        return real.doubleValue();
    }

    public double getImg() {
        return img.doubleValue();
    }

    public void printComplex() {
        System.out.println(real + " " + img + "i.");
    }
}

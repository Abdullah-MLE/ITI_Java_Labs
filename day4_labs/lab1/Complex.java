public class Complex<T extends Number> {

    private T real;
    private T img;

    public Complex(T real, T img) {
        this.real = real;
        this.img = img;
    }

    public Complex<Double> addition(Complex<? extends Number> other) {

        double r = this.real.doubleValue() + other.real.doubleValue();
        double i = this.img.doubleValue() + other.img.doubleValue();

        return new Complex<>(r, i);
    }

    public Complex<Double> sub(Complex<? extends Number> other) {

        double r = this.real.doubleValue() - other.real.doubleValue();
        double i = this.img.doubleValue() - other.img.doubleValue();

        return new Complex<>(r, i);
    }

    public void display() {
        if (img.doubleValue() < 0) {
            System.out.println(real + "" + img + "i");
        } else {
            System.out.println(real + "+" + img + "i");
        }
    }
}
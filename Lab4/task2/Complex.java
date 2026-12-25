
package task2;

public class Complex<T extends Number, R extends Number> {

    T real;
    R img;

    Complex(T real, R img) {
        this.real = real;
        this.img = img;
    }

    public void setMyvariable(T real, R img) {
        this.real = real;
        this.img = img;
    }

    public String getmyvariable() {
        return real + " + " + img + " i";
    }

    // Addition
    public Complex<Double, Double> add(
            Complex<? extends Number, ? extends Number> other) {

        double newReal = real.doubleValue() + other.real.doubleValue();

        double newImg = img.doubleValue() + other.img.doubleValue();

        return new Complex<>(newReal, newImg);
    }

    // Subtraction
    public Complex<Double, Double> subtract(
            Complex<? extends Number, ? extends Number> other) {

        double newReal = real.doubleValue() - other.real.doubleValue();

        double newImg = img.doubleValue() - other.img.doubleValue();

        return new Complex<>(newReal, newImg);
    }

    // Multiplication
    public Complex<Double, Double> multiply(
            Complex<? extends Number, ? extends Number> other) {

        double a = real.doubleValue();
        double b = img.doubleValue();

        double c = other.real.doubleValue();
        double d = other.img.doubleValue();

        double newReal = (a * c) - (b * d);
        double newImg = (a * d) + (b * c);

        return new Complex<>(newReal, newImg);
    }

    // Division
    public Complex<Double, Double> divide(
            Complex<? extends Number, ? extends Number> other) {

        double a = real.doubleValue();
        double b = img.doubleValue();

        double c = other.real.doubleValue();
        double d = other.img.doubleValue();

        double denominator = (c * c) + (d * d);

        if (denominator == 0) {
            throw new ArithmeticException("Cannot divide by zero complex number");
        }

        double newReal = ((a * c) + (b * d)) / denominator;
        double newImg = ((b * c) - (a * d)) / denominator;

        return new Complex<>(newReal, newImg);
    }
}

class Main {

    public static void main(String[] args) {

        Complex<Integer, Integer> C1 = new Complex<>(5, 3);

        Complex<Double, Double> C2 = new Complex<>(2.0, 4.0);

        System.out.println("C1 = " + C1.getmyvariable());
        System.out.println("C2 = " + C2.getmyvariable());

        System.out.println("Addition = " + C1.add(C2).getmyvariable());

        System.out.println("Subtraction = " + C1.subtract(C2).getmyvariable());

        System.out.println("Multiplication = " + C1.multiply(C2).getmyvariable());

        System.out.println("Division = " + C1.divide(C2).getmyvariable());
    }
}

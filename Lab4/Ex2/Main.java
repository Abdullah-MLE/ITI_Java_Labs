class Complex<T extends Number> {
  private T real;
  private T imag;

  public Complex(T real, T imag) {
    this.real = real;
    this.imag = imag;
  }

  public T getReal() {
    return real;
  }
  public T getImag() {
    return imag;
  }

  public Complex<Double> add(Complex<T> other) {
    double r = this.getReal().doubleValue() + other.getReal().doubleValue();
    double i = this.getImag().doubleValue() + other.getImag().doubleValue();
    return new Complex<>(r, i);
  }

  public Complex<Double> subtract(Complex<T> other) {
    double r = this.getReal().doubleValue() - other.getReal().doubleValue();
    double i = this.getImag().doubleValue() - other.getImag().doubleValue();
    return new Complex<>(r, i);
  }

  public Complex<Double> multiply(Complex<T> other) {
    double r = (this.getReal().doubleValue() * other.getReal().doubleValue())
        - (this.getImag().doubleValue() * other.getImag().doubleValue());
    double i = (this.getReal().doubleValue() * other.getImag().doubleValue())
        + (this.getImag().doubleValue() * other.getReal().doubleValue());
    return new Complex<>(r, i);
  }
}

public class Main {
  public static void main(String args[]) {
    Complex<Integer> c1 = new Complex<>(5, 8);
    Complex<Integer> c2 = new Complex<>(3, 2);

    Complex<Double> sum = c1.add(c2);
    Complex<Double> sub = c1.subtract(c2);
    Complex<Double> multi = c1.multiply(c2);

    System.out.println("Addition: " + sum.getReal() + " + " + sum.getImag() + "i");
    System.out.println("Subtraction: " + sub.getReal() + " + " + sub.getImag() + "i");
    System.out.println("Multiplication: " + multi.getReal() + " + " + multi.getImag() + "i");
  }
}
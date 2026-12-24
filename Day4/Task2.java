class Complex<T extends Number> {
  T real;
  T img;

  Complex(T real, T img) {
    this.real = real;
    this.img = img;
  }

  public void add(Complex<? extends Number> c) {
    double r = this.real.doubleValue() + c.real.doubleValue();
    double i = this.img.doubleValue() + c.img.doubleValue();
    System.out.println(r + (i >= 0 ? "+" : "") + i + "j");
  }

  public void subtract(Complex<? extends Number> c) {
    double r = this.real.doubleValue() - c.real.doubleValue();
    double i = this.img.doubleValue() - c.img.doubleValue();
    System.out.println(r + (i >= 0 ? "+" : "") + i + "j");
  }

  public void multiply(Complex<? extends Number> c) {
    double r = (this.real.doubleValue() * c.real.doubleValue())
        - (this.img.doubleValue() * c.img.doubleValue());
    double i = (this.real.doubleValue() * c.img.doubleValue())
        + (this.img.doubleValue() * c.real.doubleValue());
    System.out.println(r + (i >= 0 ? "+" : "") + i + "j");
  }
}

public class Task2 {
  public static void main(String[] args) {
    Complex<Double> c1 = new Complex<>(3.0, 2.0);
    Complex<Double> c2 = new Complex<>(1.0, 4.0);
    c1.add(c2);
    c1.subtract(c2);
    c1.multiply(c2);
  }
}

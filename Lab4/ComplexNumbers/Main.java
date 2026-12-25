class ComplexNumbers<T extends Number> {
    private T real;
    private T img;

    public ComplexNumbers(T real, T img) {
        this.real = real;
        this.img = img;
    }

    public T getReal() {
        return real;
    }

    public T getImg() {
        return img;
    }

    public ComplexNumbers<Double> Add(ComplexNumbers<T> c) {
        double r = real.doubleValue() + c.real.doubleValue();
        double i = img.doubleValue() + c.img.doubleValue();

        return new ComplexNumbers<>(r, i);
    }

    public ComplexNumbers<Double> Subtract(ComplexNumbers<T> c) {
        double r = real.doubleValue() - c.real.doubleValue();
        double i = img.doubleValue() - c.img.doubleValue();

        return new ComplexNumbers<>(r, i);
    }

    public ComplexNumbers<Double> Multiply(ComplexNumbers<T> c) {
        double r = real.doubleValue() * c.real.doubleValue();
        double i = img.doubleValue() * c.img.doubleValue();

        return new ComplexNumbers<>(r, i);
    }

    public ComplexNumbers<Double> Divide(ComplexNumbers<T> c) {
        double r = real.doubleValue() / c.real.doubleValue();
        double i = img.doubleValue() / c.img.doubleValue();

        return new ComplexNumbers<>(r, i);
    }
}


public class Main {
    public static void main(String[] args) {

        ComplexNumbers<Integer> c1 = new ComplexNumbers<>(1, 2);
        ComplexNumbers<Integer> c2 = new ComplexNumbers<>(3, 4);

        // ComplexNumbers<Double> c1 = new ComplexNumbers<>(1.0, 2.0);
        // ComplexNumbers<Double> c2 = new ComplexNumbers<>(3.0, 4.0);

        ComplexNumbers<Double> result;

        result = c1.Add(c2);
        System.out.println(result.getReal() + " + " + result.getImg() + "i");

        result = c1.Subtract(c2);
        System.out.println(result.getReal() + " + " + result.getImg() + "i");

        result = c1.Multiply(c2);
        System.out.println(result.getReal() + " + " + result.getImg() + "i");

        result = c1.Divide(c2);
        System.out.println(result.getReal() + " + " + result.getImg() + "i");
    }
}
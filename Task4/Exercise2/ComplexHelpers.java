package Exercise2;

public class ComplexHelpers
{
    public static <T extends Number> Complex<Double> add(Complex<T> c1 , Complex<T> c2 )
    {
        Double real = c1.getReal() + c2.getReal();
        Double img = c1.getImg() + c2.getImg();

        Complex<Double> res = new Complex<>(real , img);
        return  res;
    }

    public static <T extends Number> Complex<Double> sub(Complex<T> c1 , Complex<T> c2 )
    {
        Double real = c1.getReal() - c2.getReal();
        Double img = c1.getImg() - c2.getImg();

        Complex<Double> res = new Complex<>(real , img);
        return  res;
    }
}

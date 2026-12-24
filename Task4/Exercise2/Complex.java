package Exercise2;

public class Complex<T extends Number>
{
    T real;
    T img;

    public Complex(T r, T i)
    {
        real = r;
        img = i;
    }

    public double getReal()
    {
        return real.doubleValue();
    }
    public double getImg()
    {
        return img.doubleValue();
    }

}

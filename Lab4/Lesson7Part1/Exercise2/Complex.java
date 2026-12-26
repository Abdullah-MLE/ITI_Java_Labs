package Exercise2;

class Complex<T extends Number> {
    private T real;
    private T imag;

    public Complex(T real, T imag){
        this.real = real;
        this.imag = imag;
    }
    public T getReal(){
        return real;
    }
    public T getImag(){
        return imag;
    }
    @Override
    public String toString(){
        return real + " + " + imag + "i";
    }

    public static <T extends Number, U extends Number> Complex<Double> addComplex(Complex<T>num1, Complex<U> num2){
        return new Complex<Double>(num1.getReal().doubleValue() + num2.getReal().doubleValue(), 
        num1.getImag().doubleValue() + num2.getImag().doubleValue());
    }
    public static <T extends Number, U extends Number> Complex<Double> subtractComplex(Complex<T>num1, Complex<U> num2){
        return new Complex<Double>(num1.getReal().doubleValue() - num2.getReal().doubleValue(), 
        num1.getImag().doubleValue() - num2.getImag().doubleValue());
    }
    public static <T extends Number, U extends Number> Complex<Double> multiplyComplex(Complex<T>num1, Complex<U> num2){
        return new Complex<Double>(num1.getReal().doubleValue() * num2.getReal().doubleValue(), 
        num1.getImag().doubleValue() * num2.getImag().doubleValue());
    }

    public static <T extends Number, U extends Number> Complex<Double> divideComplex(Complex<T>num1, Complex<U> num2){
        return new Complex<Double>(num1.getReal().doubleValue() / num2.getReal().doubleValue(), 
        num1.getImag().doubleValue() / num2.getImag().doubleValue());
    }
}
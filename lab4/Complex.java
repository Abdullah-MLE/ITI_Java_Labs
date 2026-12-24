public class Complex<T extends Number> {
    private T real;
    private T img;

    public Complex(T real, T img) {
    this.real = real;
    this.img = img;
    }

    T getReal (){
        return this.real;
    }

    T getImg (){
        return this.img;
    }

    Complex<Double> add(Complex<T> c){
        double newReal = this.getReal().doubleValue() + c.getReal().doubleValue();
        double newImg = this.getImg().doubleValue() + c.getImg().doubleValue();
       return new Complex<Double>(newReal, newImg);
    }

    Complex<Double> sub(Complex<T> c){
        double newReal = this.getReal().doubleValue() - c.getReal().doubleValue();
        double newImg = this.getImg().doubleValue() - c.getImg().doubleValue();
       return new Complex<Double>(newReal, newImg);
    }

    Complex<Double> mult(Complex<T> c){
        double newReal = (this.getReal().doubleValue() * c.getReal().doubleValue()) 
            - (this.getImg().doubleValue() * c.getImg().doubleValue()) ;
        double newImg =(this.getReal().doubleValue() * c.getImg().doubleValue())
                            + (this.getImg().doubleValue()*c.getReal().doubleValue());
       return new Complex<Double>(newReal, newImg);
    }   
}


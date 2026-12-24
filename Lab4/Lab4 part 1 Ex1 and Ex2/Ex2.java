class Complex<T extends Number>{
    private T real;
    private T img;
    public Complex(T real,T img){
        this.real=real;
        this.img=img;
    }
    public double getReal(){
        return real.doubleValue();
    }
    public double getImg(){
        return img.doubleValue();
    }
    @Override
    public String toString() {
     
        return real+" + "+img+"i";
    }
     public static Complex<Double> addition(Complex<? extends Number> c1,Complex<? extends Number> c2) {
    return new Complex<>(
        c1.getReal() + c2.getReal(),
        c1.getImg() + c2.getImg()
        );
    }
    
    public static Complex<Double> subtraction(Complex<? extends Number> c1,Complex<? extends Number> c2){
        return new Complex<>(c1.getReal()-c2.getReal(), c1.getImg()-c2.getImg());

    }
    
    public static Complex<Double> multiplication(Complex<? extends Number> c1,Complex<? extends Number> c2){
        return new Complex<>(c1.getReal()*c2.getReal(), c1.getImg()*c2.getImg());

    }
    
    public static Complex<Double> division(Complex<? extends Number> c1,Complex<? extends Number> c2){
        return new Complex<>(c1.getReal()/c2.getReal(), c1.getImg()/c2.getImg());

    }
    
}

class Ex2 {
   
    public static void main(String args[]){
        Complex<Double> c1=new Complex<Double>(2.0, 2.0);
        Complex<Double> c2=new Complex<Double>(2.0, 2.0);
        Complex<Double> c3=Complex.addition(c1, c2);
        Complex<Double> c4=Complex.subtraction(c1, c2);
        
        System.out.println(c3.toString());
        System.out.println(c4.toString());
        
    }
}

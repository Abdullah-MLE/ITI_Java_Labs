public class Complex <T extends Number> {
    T real;
    T img;
    Complex(){}
    Complex(T real, T img){
        this.real=real;
        this.img=img;
    }
   /* Complex<T> add(Complex<T> c){
        Complex test=new Complex(c.real.doubleValue()+real.doubleValue(),c.img.doubleValue()+img.doubleValue());
        return test;
    }*/

 //1. how to make it completely generic ?
 //2. why warnings :/*Warning: Type safety: The constructor Complex(Number, Number) belongs to the raw type Complex. References to generic type Complex<T> should be parameterized
 
  /*
 Warning: Type safety: The constructor Complex(Number, Number) belongs to the raw type Complex. References to generic type Complex<T> should be parameterized
Warning: Type safety: The expression of type Complex needs unchecked conversion to conform to Complex<Double>
 
 
 
  */  
    Complex<Double> add(Complex<T> c){
        Complex<Double> obj=new Complex<>(c.real.doubleValue()+real.doubleValue(),c.img.doubleValue()+img.doubleValue());
        return obj;
    }
       Complex<Double> sub(Complex<T> c){
        Complex<Double> obj=new Complex<>(c.real.doubleValue()-real.doubleValue(),c.img.doubleValue()-img.doubleValue());
        return obj;
    }
    
}

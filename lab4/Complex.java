public class Complex <T extends Number>{
        T real;
    T img;

    Complex(T r,T i){
     real = r;
img = i;
    }
   //      Complex<T> addition(Complex<?extends Number> c){
   //              int r = this.real.intValue()+c.real.intValue();
   //              int i = this.img.intValue()+c.img.intValue();
   //           return new Complex<T>(r,i);
   //  }
       Complex<Integer> subtraction(Complex<?extends Number> c){
                int r = this.real.intValue()-c.real.intValue();
                int i = this.img.intValue()-c.img.intValue();
             return new Complex<>(r,i);
    }
       Complex<Integer> multipy(Complex<?extends Number> c){
                int r = this.real.intValue()*c.real.intValue();
                int i = this.img.intValue()*c.img.intValue();
             return new Complex<>(r,i);
    }
    <R extends Number> Complex<R> addition(Complex<? extends Number> c){
         return Complex<>(this.real+c.real,this.img+c.img);
    }
    
}

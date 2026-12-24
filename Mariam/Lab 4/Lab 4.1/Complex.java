public class Complex <T extends Number>{
    private T img;
    private T real;
     Complex (T img ,T real){
      this.img=img;
      this.real=real;
     }
      
     T getReal(){
        return  this.real;
     }
     void setReal(T real){
        this.real=real;
     }

     T getImg(){
        return  this.img;
     }
     void setImg(T img){
        this.img=img;
     }

     Complex <Double>addComplex(Complex<T>  c){
     double newImg=this.img.doubleValue()+c.img.doubleValue();
     double newReal=this.real.doubleValue()+c.real.doubleValue();
     return new Complex<Double>(newReal,newImg);
     }

         Complex <Double>subComplex(Complex<T>  c){
     double newImg=this.img.doubleValue()-c.img.doubleValue();
     double newReal=this.real.doubleValue()-c.real.doubleValue();
     return new Complex<Double>(newReal,newImg);
     }
         Complex <Double>mulComplex(Complex<T>  c){
     double newImg=this.img.doubleValue()*c.img.doubleValue();
     double newReal=this.real.doubleValue()*c.real.doubleValue();
     return new Complex<Double>(newReal,newImg);
     }


         Complex <Double>divComplex(Complex<T>  c){
            if(c.real.doubleValue()==0 || c.img.doubleValue()==0){
                return new Complex<Double>(0.0,0.0);
            }
     double newImg=this.img.doubleValue()/c.img.doubleValue();
     double newReal=this.real.doubleValue()/c.real.doubleValue();
     return new Complex<Double>(newReal,newImg);
     }



}

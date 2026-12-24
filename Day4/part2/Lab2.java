package part2;

class Complex<T extends Number>{
    T real;
    T img;
    Complex(T real,T img){
        this.real=real;
        this.img=img;
    }
    
    public Complex<Double>add(Complex<? extends Number>c){
        double r=this.real.doubleValue()+c.real.doubleValue();
        double i=this.img.doubleValue()+c.img.doubleValue();
        return new Complex<>(r,i);
    }
    public Complex<Double>sub(Complex<? extends Number>c){
        double r=this.real.doubleValue()-c.real.doubleValue();
        double i=this.img.doubleValue()-c.img.doubleValue();
        return new Complex<>(r,i);
    }
}

public class Lab2 {
    public static void main(String[] args){
        Complex<Integer>c1=new Complex<>(4, 5);
        Complex<Double>c2=new Complex<>(1.5, 2.5);
        Complex<Double>res=c1.add(c2);
        Complex<Double>res2=c1.sub(c2);
        System.out.println(res.real+" + "+res.img+" i ");
        System.out.println(res2.real+" - "+res2.img+" i ");
    } 
}



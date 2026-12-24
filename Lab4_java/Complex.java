import java.util.function.BiFunction;
public class Complex <T> {
    T img;
    T real;
    Complex(T img_n ,T real_n){
       img=img_n;
       real=real_n;
    }
    Complex addition_Subtraction(BiFunction<T, T, T> operation,Complex<T> complex2){
    return new Complex<T>(operation.apply(img,complex2.img), real) ;
    }


}

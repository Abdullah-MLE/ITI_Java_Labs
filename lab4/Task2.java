public class Task2 {
    public static void main(String[] args) {
        Complex<Integer> c1 = new Complex<>(2, 3);
        Complex<Double> c2 = new Complex<>(1.5, 2.5);
         Complex<Integer> sum = c1.addition(c2);
        Complex<Integer> difference = c1.subtraction(c2);
        Complex<Integer> product = c1.multipy(c2);

        System.out.println("C1 = " + c1.real + " + " + c1.img + "i");
        System.out.println("C2 = " + c2.real + " + " + c2.img + "i");

        System.out.println("Addition: " + sum.real + " + " + sum.img + "i");
        System.out.println("Subtraction: " + difference.real + " + " + difference.img + "i");
        System.out.println("Multiplication: " + product.real + " + " + product.img + "i");

    }
    
}

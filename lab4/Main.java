import java.util.ArrayList;

public class Main {
    public static void main(String args[]) {
        // Question 1
        ArrayList<Rectangle> r = new ArrayList<>();
        r.add(new Rectangle());
        r.add(new Rectangle());

        ArrayList<Circle> c = new ArrayList<>();
        c.add(new Circle());
        c.add(new Circle());
        Test.Testing(c);
        Test.Testing(r);

        // Question 2
        Complex<Integer> c1 = new Complex<>();
        c1.setReal(3);
        c1.setImg(4);
        Complex<Double> c2 = new Complex<>();
        c2.setReal(2.5);
        c2.setImg(3.5);
        Complex<Double> result = Complex.add(c1, c2);
        System.out.println("first complex number: " + c1.getReal() + "+" + c1.getImg() + "i");
        System.out.println("second complex number: " + c2.getReal() + "+" + c2.getImg() + "i");
        System.out.println("their addition is: " + result.getReal() + "+" + result.getImg() + "i");

        Complex<Double> sub = Complex.subtract(c1, c2);
        System.out.println("first complex number: " + c1.getReal() + "+" + c1.getImg() + "i");
        System.out.println("second complex number: " + c2.getReal() + "+" + c2.getImg() + "i");
        System.out.println("their subtraction is: " + sub.getReal() + "+" + sub.getImg() + "i");

        // Question 3
        String s1 = "Hello";
        String s2 = "World";
        String longer = StringUtils.betterString(s1, s2, (a, b) -> a.length() > b.length());
        String first = StringUtils.betterString(s1, s2, (a, b) -> true);

        System.out.println("longer: " + longer);
        System.out.println("first: " + first);

        // Question 4
        System.out.println(StringUtils.isAlphabet("Arwa2"));
        System.out.println(StringUtils.isAlphabet("Hello"));

    }
}
import Exercise1.*;
import Exercise2.*;
import Exercise3.StringFunction;
import Exercise3.StringUtils;

import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args)
    {
        ArrayList<Shape> shapes = new ArrayList<>();
        Rectangle r1 = new Rectangle();
        Rectangle r2 = new Rectangle();
        Rectangle r3 = new Rectangle();

        Circle c1 = new Circle();
        Circle c2 = new Circle();
        Circle c3 = new Circle();

        shapes.add(r1);
        shapes.add(r2);
        shapes.add(r3);

        shapes.add(c1);
        shapes.add(c2);
        shapes.add(c3);

        Test.drawShape(shapes);

        // ----------------------------------------------------------------------

        Complex<Integer> com1 = new Complex<>(1,2);
        Complex<Integer> com2 = new Complex<>(2,4);

        Complex<Double> result = ComplexHelpers.add(com1 , com2);

        System.out.println("real : " + result.getReal());
        System.out.println("img : " + result.getImg());

        // ----------------------------------------------------------------------

        StringFunction lamd = (s1 , s2) -> s1.length() >= s2.length();
        System.out.println(StringUtils.betterString("maria" , "mariaa" , lamd));

        // ----------------------------------------------------------------------
        String str = "Maria7";
        System.out.println(StringUtils.isOnlyAlphabets(str));
    }
}
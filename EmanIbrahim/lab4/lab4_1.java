import java.util.ArrayList;
import shapes.Canvas;
import shapes.Circle;
import shapes.Rectangle;
import shapes.Shape;
import complex.Complex;
import complex.ComplexMath;

public class lab4_1 {
    public static void main(String[] args) {
        ArrayList<Shape> rectangles = new ArrayList<>();
        rectangles.add(new Rectangle());
        rectangles.add(new Rectangle());
        rectangles.add(new Rectangle());

        ArrayList<Shape> circles = new ArrayList<>();
        circles.add(new Circle());
        circles.add(new Circle());
        circles.add(new Circle());

        Canvas can = new Canvas();
        can.printPic(rectangles);
        can.printPic(circles);

        Complex<Integer> com1 = new Complex<>(1, 2);
        Complex<Integer> com2 = new Complex<>(1, 2);

        Complex<Double> res1 = ComplexMath.complexAddition(com1, com2);
        Complex<Double> res2 = ComplexMath.complexMultiplication(com1, com2);

        res1.printComplex();
        res2.printComplex();
    }
}

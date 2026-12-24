package genirics;

import java.util.*;

public class Main {
	public static void main(String[] args) {
		
		   Test t = new Test();

	        ArrayList<Rectangle> rectangles = new ArrayList<>();

	        rectangles.add(new Rectangle());

	        ArrayList<Shape> shapes = new ArrayList<>();

	        shapes.add(new Circle());
	        shapes.add(new Rectangle());

	        t.test(rectangles);
	        t.test(shapes);
	        ////////////////////////////////////////
	        GenircClass<Integer> c1 = new GenircClass<>(5, 3);
	        GenircClass<Integer> c2 = new GenircClass<>(2, 4);

	        GenircClass<Double> result = c1.mult(c2);
//	        GenircClass<Double> result = c1.add(c2);

	        result.display();
	}
}

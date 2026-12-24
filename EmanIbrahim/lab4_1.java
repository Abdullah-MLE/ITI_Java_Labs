import java.util.ArrayList;
import java.util.List;

abstract class Shape {
	abstract void draw();
}
class Circle extends Shape {
	@Override
	void draw() {
		System.out.println("Circle");
	}
}
class Rectangle extends Shape {
	@Override
	void draw() {
		System.out.println("Rectangle");
	}
}
class Canvas {
	void printPic(List <? extends Shape> shapes) {
		for (Shape s:shapes) {
			s.draw();
		}
	}
}

class Complex<T extends Number> {
	T real, img;
	Complex(T r, T i) {
		this.real = r;
		this.img = i;
	}
	double getReal() {return real.doubleValue();}
	double getImg() {return img.doubleValue();}
	
	void printComplex() {
		System.out.println(real + " " + img + "i.");
	}
}

class ComplexMath {
	public static <T extends Number, U extends Number> Complex<Double> complexAddition(Complex<T> c1, Complex<U> c2) {
		double real = c1.getReal() + c2.getReal();
		double img = c1.getImg() + c2.getImg();
		return new Complex<Double>(real, img);
	}
	public static <T extends Number, U extends Number> Complex<Double> complexMultiplication(Complex<T> c1, Complex<U> c2) {
		double real = c1.getReal() * c2.getReal() - c1.getImg() * c2.getImg();
		double img = c1.getReal() * c2.getImg() + c1.getImg() * c2.getReal();
		return new Complex<Double>(real, img);
	}
}
 
class lab4_1 {
	public static void main (String[] args) {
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

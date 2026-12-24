import java.util.ArrayList;
import java.util.List;

public class Test {
 
    static void  drawShapes(Shape[] shapes){
        for(Shape s:shapes){
            s.draw();
        }
    }
      static void  drawShapes2(
       List<? extends Shape> shapes
      ){
        for(Shape s:shapes){
            s.draw();
        }
    }
     static void  drawShapes3(List<Shape> shapes){
        for(Shape s:shapes){
            s.draw();
        }
    }
    public static void main(String[] args) {
        Shape[] arr1 = {
             new Rectangle(),
          new Circle()
        };
        drawShapes(arr1);

           Rectangle[] arr2 = {
             new Rectangle(),
          new Rectangle()
         
        };
        drawShapes(arr2);
List<Rectangle> r = new ArrayList<>();
r.add(new Rectangle());
r.add(new Rectangle());

List<Shape> s = new ArrayList<>();
s.add(new Circle());
s.add(new Rectangle());

drawShapes2(r); // A
drawShapes2(s); // B
//drawShapes3(r); //error 
drawShapes3(s);

    }

}

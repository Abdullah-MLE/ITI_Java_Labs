import java.util.ArrayList;
import java.util.List;

public class test {
    public void drawShape(List <? extends Shape> lists){
     for(Shape s:lists){
        s.draw();
     }
    }


    public static void main(String args[]){
     ArrayList<Rectangle> list1=new ArrayList<Rectangle>(List.of(new Rectangle(),new Rectangle()));
     ArrayList<Shape> list2=new ArrayList<Shape>(List.of(new Circle(),new Rectangle()));
   
      
     test t=new test();
     t.drawShape(list1);
     t.drawShape(list2);

     Complex<Double> c1=new Complex<Double>(3.0, 2.0);
     Complex<Double> c2=new Complex<Double>(6.0, 5.0);
     c1=c1.addComplex(c2);
     System.out.println("Real : "+c1.getReal()+"  Img : "+c1.getImg());
    
    }
}

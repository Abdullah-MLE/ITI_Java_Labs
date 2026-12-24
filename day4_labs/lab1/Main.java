import java.util.ArrayList;
import java.util.Collections;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

        public static void main(String[] args) {
            Complex c1 = new Complex(-10,20);
            c1.display();

//            ArrayList<Rectangle> lsRec = new ArrayList<>();
//            lsRec.add(new Rectangle(10));
//            lsRec.add(new Rectangle(15));
//            lsRec.add(new Rectangle(20));
//
//            ArrayList<Circle> lsCir = new ArrayList<>();
//            lsCir.add(new Circle(10));
//            lsCir.add(new Circle(15));
//            lsCir.add(new Circle(20));
//
//            testMethod(lsRec);
//            testMethod(lsCir);


        }
    public static void testMethod(ArrayList<? extends Shape> shapes){
        for (Shape sh: shapes){
            sh.draw();

        }
    }

}






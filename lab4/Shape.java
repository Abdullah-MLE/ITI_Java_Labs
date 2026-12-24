//Question1
import java.util.ArrayList;

abstract class Shape{
    abstract void draw();
}

class Rectangle extends Shape{
    void draw(){
        System.out.println("Draw Rectangle");
    }
}

class Circle extends Shape{
    void draw(){
        System.out.println("Draw Circle");
    }
}

class Test{
    public static void drawShape(ArrayList<? extends Shape>list){
        for(Shape s : list ){
            s.draw();
        }
    }
}



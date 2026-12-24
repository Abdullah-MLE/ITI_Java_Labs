public class Circle extends Shape{
    double radius;
    Circle(){
    }
    Circle(double radius){
        this.radius=radius;
    }

    @Override
    void draw(){
        System.out.println("Circle Drawn With Radius : "+radius);
    }
}

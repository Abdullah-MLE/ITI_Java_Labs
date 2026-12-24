public class Rectangle extends Shape{
    double width;
    double height;
    Rectangle(){}
    Rectangle(double width, double height){
        this.width=width;
        this.height=height;
    }
    @Override
    void draw(){
        System.out.println("Rectangle Drawn with Width : "+width +"and Height : "+height);
    }

}

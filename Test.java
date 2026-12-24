import java.util.ArrayList;
public class Test {



 public static void drawPics(ArrayList<? extends Shape> lists){
for(Shape s:lists){

s.draw();
}


}
public static void main(String[] args) {
    ArrayList<Shape> list1=new ArrayList<>();
    list1.add(new Rectangle(2,4));
    list1.add(new Circle(2.5));
    ArrayList<Shape> list2=new ArrayList<>();
  list2.add(new Rectangle(6,4));
    list2.add(new Circle(3.7));
      list2.add(new Rectangle(5,9));
    list2.add(new Circle(2.5));
    drawPics(list1);
    System.out.println("List 1 Drawn Starting list 2");
    drawPics(list2);

}
}

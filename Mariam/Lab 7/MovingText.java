import javax.swing.JLabel;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class MovingText extends JFrame{
     Thread moveText;
     JLabel label=new JLabel();
    MovingText(){
        this.setTitle("Java App!");
        label.setText("Hello there!");
        this.add(label);
        moveText= new Thread(new InnerMovingText());
        moveText.start();
    }

    public class InnerMovingText implements Runnable {

     
      @Override
      public void run(){
        int xCoordinates=0;
        while (true) {
       label.setLocation((xCoordinates)%getWidth(), 0);
        xCoordinates+=5;
       
            try{
             Thread.sleep(50);
            }catch(InterruptedException e){
                e.printStackTrace();
            }
           
        }
      }
        
    }
public  static void main(){
MovingText mt=new MovingText();
mt.setBounds(20,30,500,300);
mt.setVisible(true);

}

}

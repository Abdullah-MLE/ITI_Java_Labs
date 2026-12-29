import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.BorderLayout;
import java.lang.classfile.Label;

public class marquee2 extends JFrame {
     Thread th;
    int place;
    JLabel Label1 = new JLabel();
    JLabel Label2 = new JLabel();
    marquee2(){
        place=0;
         this.setTitle("Date & Time Frame Application");
        Label1.setHorizontalAlignment(JLabel.CENTER);
        Label1.setText("java world");
        Label2.setText("java world");
        this.setLayout(null);
        Label1.setBounds(place, 50, 150, 25);
        Label2.setBounds(-150, 50, 150, 25);
        this.add(Label1);
         this.add(Label2);
        th =new Thread(new marqueeThread() );
        th.start();
    }
   public class marqueeThread implements Runnable{
         public void run(){
              try{
            while (true) {
                if(place>=600){
                    place=0;
                    Label2.setBounds(-150, 50, 150, 25);
                }else if(place+150>=600){
                     Label2.setBounds(place-600, 50, 150, 25);
                          place=place+10;
                }else{
                     place=place+10;
                }
               
               Label1.setBounds(place, 50, 150, 25);
             marquee2.this.add(Label1);
               marquee2.this.add(Label2);
              Thread.sleep(1000);
              }
        }catch(Exception e){
              Thread.currentThread().interrupt();
        }

            }

         }
    
     public static void main(String[] args){
    marquee app = new marquee();
    app.setBounds(50, 50, 600, 400);
    app.setVisible(true);
    
   }
    
}


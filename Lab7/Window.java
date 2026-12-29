//import javax.swing.*;
//
//public class DateTimeApp extends JFrame {
//
//    public DateTimeApp() {
//        setTitle("My First Window");
//        setBounds(50, 50, 600, 400);
//        setVisible(true);
//    }
//
//    public static void main(String[] args) {
//        new DateTimeApp();
//    }
//}


import java.util.Date;
import javax.swing.JFrame;
public class Window extends JFrame
{
    //Thread th;
    Date d = new Date();
    public Window(){
        this.setTitle(d.toString());
        //th = new Thread(this);
        //th.start();
    }
    class Mythread implements Runnable
    {

        Thread th;
        Mythread ()
        {
            th=new Thread(this);
            th.start();
        }


        @Override
        public void run() {
            while (true) {
                d = new Date();
                Window.this.setTitle(d.toString());

                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();                    break;
                }
            }
        }


    }

    public static void main(String[] args)

    {
        Window app = new Window();
        app.setBounds(50,50,600,400);
        app.setVisible(true);
    }
        Mythread mythread= new Mythread();



}
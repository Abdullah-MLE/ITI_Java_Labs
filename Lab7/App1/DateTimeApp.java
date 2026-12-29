// package Lab7.App1;

import java.util.Date;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

class DateTimeApp extends JFrame {
    private static class Holder {
        private final static DateTimeApp instance = new DateTimeApp();
    }

    public static DateTimeApp getInstance(){
        return Holder.instance;
    }

    
    private DateTimeApp(){
        this.setTitle("Date Time");
        this.setBounds(50, 50, 600, 400);
        Thread thread1 = new Thread(new DateThread(), "DateThread1");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        thread1.setDaemon(true);
        thread1.start();
    }
    
    private class DateThread implements Runnable{
        private final JLabel label = new JLabel("", SwingConstants.CENTER);
        private DateThread(){
            DateTimeApp.this.add(label);
        }
        @Override
        public void run(){
            while(true) {
                label.setText(new Date().toString());
                try{
                    Thread.sleep(1000);
                } catch(InterruptedException ex){
                    System.out.println(ex.getMessage());
                }
            }
        }
    }
}

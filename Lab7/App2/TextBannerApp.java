
import java.util.Date;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

class TextBannerApp extends JFrame {
    private static volatile String sentence;
    private static class Holder {
        private final static TextBannerApp instance = new TextBannerApp();
    }

    public static TextBannerApp getInstance(String Sentence){
        sentence = Sentence;
        return Holder.instance;
    }

    
    private TextBannerApp(){
        this.setTitle("Text Banner");
        this.setBounds(50, 50, 600, 400);
        this.setLayout(null);
        Thread thread1 = new Thread(new DateThread(), "DateThread1");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        thread1.setDaemon(true);
        thread1.start();
    }
    
    private class DateThread implements Runnable{
        private int currentX = 0;
        private final JLabel label = new JLabel("");
        private DateThread(){
            label.setText(sentence);
            label.setSize(label.getPreferredSize());
            label.setLocation(currentX,150);
            TextBannerApp.this.add(label);
        }
        @Override
        public void run(){
            while(true) {
                // label.setText(sentence);
                SwingUtilities.invokeLater(() -> {
                    label.setLocation(currentX, label.getY());
                    currentX++;
                    if(currentX > TextBannerApp.this.getContentPane().getWidth()){
                        currentX = - label.getWidth();
                    }
                });
                try{
                    Thread.sleep(10);
                } catch(InterruptedException ex){
                    System.out.println(ex.getMessage());
                }
            }
        }
    }
}

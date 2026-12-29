import javax.swing.JFrame;
import javax.swing.JLabel;



public class TextBanner extends JFrame{
    Thread th;
    JLabel textJLabel=new JLabel();
    TextBanner(){
        this.setTitle("Banner");
        textJLabel.setText("Javaaaaaa");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(null);

        textJLabel.setBounds(0, 150, 250, 40);
        this.add(textJLabel);
        th=new Thread(new BannerThread());
        th.start();
    }

    public class BannerThread implements Runnable {
            int x=0;
            public  void run(){
                while (true) {
                    x += 3;

                    if (x > getWidth()) {
                        x = -textJLabel.getWidth();
                    }

                    textJLabel.setLocation(x, 150);

                    try {
                        Thread.sleep(20);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        break;
                    }
                }
            }
    }
    public static void main(String[] args) {
        TextBanner app=new TextBanner();
        app.setBounds(50,50,600,400);
        app.setVisible(true);
    }
}

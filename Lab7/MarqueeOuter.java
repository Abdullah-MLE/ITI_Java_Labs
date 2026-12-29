import javax.swing.SwingUtilities;
import java.awt.BorderLayout;
import java.awt.Dimension;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class MarqueeOuter extends JFrame {
Thread th;
JPanel panel=new JPanel();
JLabel label=new JLabel();
String s="Java World";

public MarqueeOuter(){
    this.setTitle("Marquee Application");
    panel.setLayout(null);
    label.setText(s);
    Dimension size=label.getPreferredSize();
    label.setBounds(0,150,size.width,size.height);
    label.setHorizontalAlignment(JLabel.CENTER);
    panel.add(label);
    this.add(panel,BorderLayout.CENTER);
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    th=new Thread(new MarqueeInner());
    th.start();
}

public static void main(String[] args){
    MarqueeOuter app=new MarqueeOuter();
    app.setBounds(50,50,600,400);
    app.setVisible(true);
}

private class MarqueeInner implements Runnable{

public void run(){
    while(true){
        try{
        SwingUtilities.invokeLater(()->{
        int x=label.getX()+2;
        if(x>panel.getWidth()){
            x=-label.getWidth();
        }
        label.setLocation(x, label.getY());

        });
        Thread.sleep(20);
}
catch(InterruptedException error){
    System.out.println(error);
    break;

}
}}
}
}
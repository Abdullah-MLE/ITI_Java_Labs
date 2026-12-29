package DateTimeApp;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.util.Date;

import javax.swing.JFrame;
import javax.swing.JLabel;

public class TextApp extends JFrame implements Runnable {
	Thread th;

	JLabel customStr = new JLabel();
	private int x = 0;

	public TextApp() {
		this.setTitle("string");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);// to ensure closing thread
//		customStr.setHorizontalAlignment(JLabel.CENTER);
		this.setLayout(null);
		customStr.setLocation(10, 150);
		customStr.setSize(200, 30);
		customStr.setText("Java World");
		this.add(customStr);
	//	Dimension size = customStr.getPreferredSize();
		th = new Thread(this);
		th.start();
	}

	public static void main(String[] args) {
		TextApp app = new TextApp();
		app.setBounds(50, 50, 600, 400);
		app.setVisible(true);
	}

	@Override
	public void run() {

		while (true) {
			x += 10;
			x = x > getWidth() ? -customStr.getWidth() : x;
			customStr.setLocation(x, customStr.getY());
			try {
				Thread.sleep(30);
			} catch (InterruptedException e) {
				e.printStackTrace();
				break;

			}
		}

	}

}
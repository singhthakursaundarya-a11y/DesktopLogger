import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class Viewer extends JFrame implements  Runnable{
	
	JLabel L1;
	Thread t1;
	int i =0;
	
	
	public Viewer() {
		this.setVisible(true);
		this.setSize(100,100);
	
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		L1  = new JLabel();
		this.getContentPane().add(L1);
		
		t1 = new Thread(this);
		t1.start();
	}
	
	
	public void run() {
		
		for(;;) {
			try {
				ImageIcon ico = new ImageIcon("d:\\pic\\"+i+".jpg");
				L1.setIcon(ico);
				t1.sleep(300);
			}
			catch(Exception e) {
				
			}
		}	
	}
	
	
	
	public static void main(String[] args) {
	
		new Viewer();
		
	}
}

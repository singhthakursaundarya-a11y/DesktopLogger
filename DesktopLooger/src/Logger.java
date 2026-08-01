import javax.imageio.ImageIO;
import javax.swing.*;

import java.awt.Rectangle;
import java.awt.Robot;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.*;


public class Logger extends JFrame implements ActionListener, Runnable {
	
	JButton b1,b2;
	JPanel p1;
	Thread t1;
	int i = 0; 
	
	public Logger() {
		this.setVisible(true);
		this.setSize(100,100);
		
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		b1 = new JButton("Start");
		b2 = new JButton("Stop");
		p1 = new JPanel();
		p1.add(b1);
		p1.add(b2);
		this.getContentPane().add(p1);
		
		b1.addActionListener(this);
		b2.addActionListener(this);
		
	}
	
	
	public void run() {
		
		for(;;) {
			try {
				
			    //this.setTitle(new java.util.Date().toString());
			    //t1.sleep(1000);
			
			    Robot r = new Robot();
			    
			    
			    BufferedImage img = 
			    r.createScreenCapture(new Rectangle(getToolkit().getScreenSize()));
			
			    
			    ImageIO.write(img, "jpg" , new File("d:\\pic\\"+i+".jpg"));
			    i++;
			    t1.sleep(300);
			    
			}
			catch(Exception e) {
				
			}
		}
	}
	
	@SuppressWarnings("removal")
	public void actionPerformed(ActionEvent e) {
		if(e.getSource() == b1) {
			
			try {
			t1 = new Thread(this);
			t1.start();
		     }
		catch(Exception e1) {
			
		    }
		}
		else {
			t1.stop();
		}
	}
	
	
	public static void main(String[] args) {
		new Logger();

	}

	
}

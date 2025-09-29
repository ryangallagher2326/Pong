

import javax.swing.JFrame;


public class MyFrame extends JFrame {
	
	
	
	
	public MyFrame(int width, int height) {
		
		
		Layout layout = new Layout();
		StartScreen start = new StartScreen();
		
		this.setSize(width, height);
		this.setLayout(null);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		layout.setBounds(0, 0, width, height);
		start.setBounds(0, 0, width, height);		
		
		this.add(layout);
		this.add(start);
		
		this.setComponentZOrder(start, 0);
		this.setComponentZOrder(layout, 1);
		
			
		
		
		
		
		this.setVisible(true);
		
		
		}

	
	
	
	
	
}

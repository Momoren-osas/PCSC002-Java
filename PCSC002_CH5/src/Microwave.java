import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class Microwave extends JFrame{
	public Microwave() {
	JPanel p1 = new JPanel(new GridLayout(4, 3));
	
	for (int i = 1; i <= 9; i++) {
	       p1.add(new JButton(" " + i));
       }
		
	p1.add(new JButton(" " + 0));
	p1.add(new JButton("Start"));
	p1.add(new JButton("Stop"));
	
	JPanel p2 = new JPanel(new BorderLayout());
	p2.add(new JTextField("Time to be displayed here"), BorderLayout.NORTH);
	p2.add(p1, BorderLayout.CENTER);
	
	add(new JButton("Food to be placed here"), BorderLayout.CENTER);
	add(p2, BorderLayout.EAST);
    	}
	
public static void main(String[] args) {
	Microwave mic = new Microwave();
	mic.setTitle("The Front View of a Microwave Oven");
	//mic.setSize(500,300);
	mic.pack();
	mic.setResizable(false);
	mic.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	mic.setLocationRelativeTo(null);
	mic.setVisible(true);
	}

}


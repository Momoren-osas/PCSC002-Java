import javax.swing.*;
public class MyFrame {
	public static void main(String[]args) {
		JFrame frame = new JFrame("Test Frame");
		
		//Add a button to the frame
		JButton jbtok = new JButton("OK");
		frame.add(jbtok);
		
		frame.setSize(400,300);
		frame.setVisible(true);
		frame.setLocationRelativeTo(null);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
}

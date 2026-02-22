import javax.swing.*;

public class TestButtonIcons extends JFrame {
	public static void main(String[] args) {
		//Create a frame and set its properties
		JFrame frame = new TestButtonIcons();
		frame.setTitle("ButtonIcons");
		frame.setSize(400,200);
		frame.setLocationRelativeTo(null); //Center the frame
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);
	}
	
	public TestButtonIcons() {
		ImageIcon ukIcon = new ImageIcon("D:\\Flags\\france.jpg");
		ImageIcon myIcon = new ImageIcon("D:\\Flags\\Germany.jpg");
		ImageIcon frIcon = new ImageIcon("D:\\Flags\\Russia.jpg");
		
		JButton jbt = new JButton("Click it", ukIcon);
		jbt.setPressedIcon(myIcon);
		jbt.setRolloverIcon(frIcon);
		
		add(jbt);
	}
}

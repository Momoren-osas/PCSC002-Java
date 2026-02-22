import javax.swing.JOptionPane;

public class Student {
	public static void main(String[] args) {
		
		String name = JOptionPane.showInputDialog(null, "Enter your name: ");
		
		JOptionPane.showMessageDialog(null, "Your name is: "+name);
	}
}

import javax.swing.JOptionPane;

public class UserInput {
		public static void main(String[] args) {
		
		String userEnters = JOptionPane.showInputDialog(null, "Enter a number: ");
		int number = Integer.parseInt(userEnters);
		JOptionPane.showMessageDialog(null, "You entered the number "+ number+".");
		
		System.out.println("You entered the number "+ number+".");
	}
	
}

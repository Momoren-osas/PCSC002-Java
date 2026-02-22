import javax.swing.JOptionPane;

public class InputOutputArea {
	public static void main(String[] args) {
		
		String enterBreadth = JOptionPane.showInputDialog(null, "Rectangle Breadth");
		String enterHeight = JOptionPane.showInputDialog(null, "Rectangle Height");
		
		
		int breadth = Integer.parseInt(enterBreadth);
		int height = Integer.parseInt(enterHeight);
		
		int area = breadth * height;
		JOptionPane.showMessageDialog(null, "Area= "+ area, "Area of a Rectangle", JOptionPane.INFORMATION_MESSAGE);
		
	}
}

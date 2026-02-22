import javax.swing.JOptionPane;
import javax.swing.JTextField;
import java.text.DecimalFormat;

public class GuiCalculator {
	public static void main(String[]args) {
		String[] operators = {"addition","subtraction","multiplication","division","remainder"};
		Object selectedOperators =JOptionPane.showInputDialog(null, "Select the operator that you want to use", "Select Operators", JOptionPane.QUESTION_MESSAGE, null, operators, operators);
		
		JTextField numberOne = new JTextField();
		JTextField numberTwo = new JTextField();
		DecimalFormat df = new DecimalFormat("0.00");
		
		Object[] message = {
				"Number 1:", numberOne,
				"Number 2:", numberTwo,
		};
		
		int option = JOptionPane.showConfirmDialog(null, message, "Calculator", JOptionPane.OK_CANCEL_OPTION);
		
		if (option == JOptionPane.OK_OPTION) {
			double answer;
			double number1 = Double.parseDouble(numberOne.getText());
			double number2 = Double.parseDouble(numberTwo.getText());
			switch(selectedOperators.toString()) {
				case "addition":
					answer = number1 + number2;
					JOptionPane.showMessageDialog(null, "The total sum of the two numbers is "+df.format(answer),"Addition",JOptionPane.INFORMATION_MESSAGE);
					break;
				case "subtraction":
					answer= number1 - number2;
					JOptionPane.showMessageDialog(null, "The difference of the two numbers is "+df.format(answer),"Subtraction",JOptionPane.INFORMATION_MESSAGE);
					break;
				case "multiplication":
					answer= number1 * number2;
					JOptionPane.showMessageDialog(null, "The multiplication of the two numbers is "+df.format(answer),"Multiplication",JOptionPane.INFORMATION_MESSAGE);
					break;
				case "division":
					if(number2 != 0) {
						answer= number1 / number2;
						JOptionPane.showMessageDialog(null, "The division of the two numbers is "+df.format(answer),"Division",JOptionPane.INFORMATION_MESSAGE);
						break;
					}
					else {
						JOptionPane.showMessageDialog(null, "Arithmetic Error", "Maths Error",JOptionPane.ERROR_MESSAGE);
						break;
					}
				case "remainder":
					if(number2 != 0) {
						answer= number1 % number2;
						JOptionPane.showMessageDialog(null, "The remainder of the two numbers is "+df.format(answer),"Remainder",JOptionPane.INFORMATION_MESSAGE);
						break;
					}
					else {
						JOptionPane.showMessageDialog(null, "Arithmetic Error", "Maths Error",JOptionPane.ERROR_MESSAGE);
						break;
					}
			}
		}
		else {
			JOptionPane.showMessageDialog(null, "You have closed the menu","Exiting program",JOptionPane.INFORMATION_MESSAGE);
		}
	}
}

import java.util.Scanner;
import javax.swing.JComboBox;

public class test {
	public static void main(String[]args) {
		Scanner input = new Scanner(System.in);
		int [] SumOfArray = {10,20,30,40,50,60};
		int sum = 0;
		for (int i = 0;i < 6;i++){
			sum += SumOfArray[i];
		}
		System.out.print(sum);
		int number = SumOfArray[1]+SumOfArray[2];
		if (number > 2 || number < 2 && number == 2) {
			
		}
		
		String[] fruits = {"Apple", "Banana", "Orange"};
		JComboBox<String> fruitComboBox = new JComboBox<>(fruits);
	}
}

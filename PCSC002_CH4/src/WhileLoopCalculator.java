import java.util.Scanner;
public class WhileLoopCalculator {
	public static void main(String[]args) {
		Scanner input = new Scanner(System.in);
		
		double sum = 0.0, avg = 0.0, count = 0.0, number = 0.0;
		while (number != -1) {
			System.out.println("Enter any number, and enter -1 to stop");
			number = input.nextDouble();
			count++;
			
			sum += number;
			avg = sum / count;
		}
		System.out.println("The sum of numbers is " + sum + "\nThe total average of numbers is " +avg);
		input.close();
	}
}

import java.util.Scanner;
public class SentinelLoop {
	public static void main(String[]args) {
		int number, sum = 0, count = 0;
		Scanner input = new Scanner(System.in);
		System.out.println("Enter any number, or 0 to stop");
		number = input.nextInt();
		// number zero(0) is the sentinel value
		while (number != 0) {
			sum += number;
			count++;
			
			System.out.println("Enter another number, or 0 to stop");
			number = input.nextInt();
		}
		
		System.out.println("The sum of numbers = "+ sum +"\nThe count of numbers you entered is " + count);
		input.close();
	}
}

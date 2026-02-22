import java.util.Scanner;
public class AnalyzeNumber {
	public static void main(String[] args) {
		final int NUMBER_OF_ELEMENTS = 10; // Creates an array of 10 elements
		double[] numbers = new double[NUMBER_OF_ELEMENTS];
		double sum = 0;
		
		Scanner input = new Scanner(System.in);
		for (int i=0; i < NUMBER_OF_ELEMENTS; i++) {
			System.out.print("Enter a new number: "); //Stores the numbers into an array
			numbers[i] = input.nextDouble();
			sum += numbers[i]; // Adds each number to sum
		}
		double average = sum / NUMBER_OF_ELEMENTS;
		
		int count = 0; // The number of elements above average
		for (int i = 0; i < NUMBER_OF_ELEMENTS; i++)
			if(numbers[i] > average)
				count++;
		
		System.out.println("Average is " + average);
		System.out.println("Number of elements above the average " + count);
		input.close();
		}
}

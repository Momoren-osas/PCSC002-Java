import java.util.Scanner;

public class Gpa {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		System.out.println("Please input your course GPA:");
		double gpa = input.nextDouble();
		
		if (gpa > 2.5) {
			System.out.println("Congratulations, you PASSED!");
		}
		
		input.close();
	}
}

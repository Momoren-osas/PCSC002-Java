import java.util.Scanner;

public class ExamEligibilityChecker {
	public static void main(String[]args) {
		Scanner input = new Scanner(System.in);
		
		System.out.println("Please input the total classes in the semester :");
		int totalClasses = input.nextInt();
		
		System.out.println("Please input the total number of classes you attended :");
		int totalClassesAttended = input.nextInt();
		
		System.out.println("Please input your assignment 1 score out of 15% (e.g 10/15%) :");
		double assignment1 = input.nextDouble();
		
		System.out.println("Please input your assignment 2 score out of 15% (e.g 10/15%) :");
		double assignment2 = input.nextDouble();
		
		System.out.println("Please input your assignment 3 score out of 20% (e.g 16/20%) :");
		double assignment3 = input.nextDouble();
		
		input.close();
		
		int attendanceRate = 100 * totalClassesAttended / totalClasses;
		double totalAssignmentScore = (assignment1 + assignment2 +assignment3) * 2;
		
		boolean isNegative = false;
		
		final double[] CHECKLIST = {totalClasses, totalClassesAttended, assignment1, assignment2, assignment3};
		for (double n:CHECKLIST) {
			if (n < 0) {
				System.out.println("\nPlease don't use NEGATIVE values");
				isNegative = true;
				break;
			}
		}
		
		if (isNegative == false) {
			System.out.println("\nYour total attended classes is "+ totalClassesAttended + "/"+ totalClasses);
			System.out.println("Your attendance rate is : "+Math.min(attendanceRate, 100)+"%");
			System.out.println("Your total assignment score is : "+Math.min(Math.round(totalAssignmentScore), 100)+"%");
			
			if (attendanceRate >= 75 && totalAssignmentScore >= 50) {
				System.out.println("_________________________________________\nYou're allowed to sit for your exam");
			}
			else {
				System.out.println("_________________________________________\nYou're not allowed to sit for your exam");
			}
		}
	}
}

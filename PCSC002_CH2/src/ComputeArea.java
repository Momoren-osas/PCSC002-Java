
public class ComputeArea {
	/** Main method */
	public static void main (String[] args) {
		double radius;
		double area;
		final double PI = 3.14159;
		
		//assign a radius
		radius = 20.0;
		
		//compute area
		area = radius * radius * PI;
				
		//display results
		System.out.println("The area for the cicle of " + radius + " is " + area);
	}
}

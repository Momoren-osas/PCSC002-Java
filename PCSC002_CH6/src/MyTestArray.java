public class MyTestArray {
	public static void main (String[] args) {
		
		double[] myarray = {0.5, 1.2, 2.2, 3.4, 4.7};//array initializer format
		for (int k = 0; k < myarray.length; k++) {
			System.out.println(myarray[k]);
		}
		
		double aggregate = 0;
		for (int k = 0; k < myarray.length; k++) {
			aggregate +=myarray[k];
		}
		
		System.out.println("Aggregate value = " + aggregate);
		double maxval = myarray[0];
		for (int k = 1; k < myarray.length; k++) {
			if (myarray[k] > maxval)
				maxval = myarray[k];
		}
       System.out.println("Max Value is " + maxval);
	}
}

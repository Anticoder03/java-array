package day2;

public class Array1Demo {

	public static void main(String[] args) {
		// creation array
		int a[] = {10,20,30,40};
		
		//array traversal 
		for (int i=0;i<a.length;i++) {
			System.out.println("a[" + i + "]" + " = " + a[i]);
		}
		
		//for each
		for (int i : a) {
			System.out.println("For Each = " + i);
		}

	}

}

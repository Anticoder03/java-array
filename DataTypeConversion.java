package day2;

public class DataTypeConversion {
	public static void main(String[] args) {
		System.out.println("------------------------WIDENING------------------------");
		System.out.println("no data lose");
		System.out.println("data lose 23 -> 23.0 (no lose of data 	)");
		int a=23;
		double b = a;
		System.out.println("int type a: " + a);
		System.out.println("double type b: " + b);
		
		System.out.println("------------------------NARROWING------------------------");
		System.out.println("data lose 20.34 -> 20 (the .34 is lost)");
		double c = 20.34;
		int d = (int)c;
		System.out.println("double type c: " + c);
		System.out.println("int type d: " + d);
	}
}

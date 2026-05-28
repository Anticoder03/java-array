package day2;

public class Array2Demo {

	public static void main(String[] args) {
		int daily[] = {100,200,300,400,500,600,700,800};
		int Bill = 800,sum=0;
		
		for (int i = 0;i<=daily.length;i++) {
			sum += daily[i];
			if (sum >= Bill) {
				System.out.println("You can pay bill at day : " + (i+1));
				break;
			}
		}
		
 
	}

}

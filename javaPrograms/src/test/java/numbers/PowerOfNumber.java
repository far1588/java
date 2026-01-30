package numbers;

import java.util.Scanner;

public class PowerOfNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		 System.out.println("Enter the number");
		int num = sc.nextInt();
		System.out.println("Enter the power number");
	    int power = sc.nextInt();
			
			int result=1;
			for(int i=0;i<power;i++) {
				result=result*num;
			}
			System.out.print(result);
	}
}		
	
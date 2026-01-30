package arrays;

public class PrintMissingNumbers {

	public static void main(String[] args) {
		

		int [] a= {1,2,3,5};
		for(int i=0;i<10;i++) {
			
			if(i==1||i==2||i==3||i==5) {
				continue;
				
			}
			System.out.println(i);
		}
		}
}	
			
		
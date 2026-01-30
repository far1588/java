package numbers;

public class PrimeNumber {

	public static void main(String[] args) {
		int num=2;
		boolean flag=true;
		if(num<2) {
			flag=false;
		}
		else {
			for(int i=2;i<=num-1;i++) {
				if(num%i==0) {
					flag=false;
					break;
				}
			}
		}
      if(flag==true) {
    	  System.out.println(num +" is a prime");
      }else
    	  System.out.println(num +" is not prime");
	}

}

package numbers;

public class Palindrome {

	public static void main(String[] args) {
		int n=2002;
		int temp=n;
		int rev=0;
		while(n>0) {
			int d=n%10;
			rev=rev*10+d;
			n=n/10;
		}
      if(rev==temp) {
    	  System.out.println(temp+" it is a palindrom");
      }else
    	  System.out.println(temp+" its not a palindrom");
	}

}

package practice;

import java.util.Scanner;

public class StringIsPalindromeUsingUserInput {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a sentence");
		String s=sc.nextLine();
//	String	str=s.replace(" ", "").toLowerCase();
        String	[]	str=s.split(" ");
                
       for(int i=str.length-1;i>=0;i--) {
    	  String s1=str.toString().toLowerCase();
    	  System.out.print(s1+" ");
    	  if(s.equals(s1)) {
    		  System.out.print("it is pal");
    	  }else {
    		  System.out.print("its not pal");
    	  }
       }

	}

}

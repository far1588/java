 package stringProgrammsForSentence;

import java.util.Arrays;

public class SwapFirstWordAndLastWord {

	public static void main(String[] args) {
		String s="I am Sumanth";
	   String[]	str=s.split(" ");
		String temp=str[str.length-1];
		System.out.println(temp);
		str[str.length-1]=str[0];
		System.out.println(str[str.length-1]);
		str[0]=temp;
		System.out.println(str[0]);
		System.out.println(Arrays.toString(str));

	}

}

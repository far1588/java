package ey;

import java.util.Arrays;

public class SwapFirstAndLast {

	public static void main(String[] args) {
		String a="my name is masiha";
String	[]	str=a.split(" ");
		for(int i=0;i<str.length;i++) {
			String temp=str[str.length-1];
			str[str.length-1]=str[i];
			str[i]=temp;
		}
		System.out.println(Arrays.toString(str));
		}

	}



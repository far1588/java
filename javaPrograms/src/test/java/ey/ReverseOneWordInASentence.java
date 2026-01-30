package ey;

import java.util.Scanner;

public class ReverseOneWordInASentence {

	public static void main(String[] args) {

		//String s="my name is masiha";
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a sentence");
		String s = sc.nextLine();
		System.out.println("Enter which one letter to be reversed");
		String s1 = sc.nextLine();
		System.out.println("Enter the index number");
		int index = sc.nextInt();
		
		//String s1="name";
		String[] st = s.split(" ");
		String r="";
		String str=st[index];
		for(int i=0;i<st.length;i++) {
			
		if(st[i].equals(s1)) {
			
			for(int j=s1.length()-1;j>=0;j--) {
				r=r+s1.charAt(j);
			}
			
			String t=s.replace(st[index],r);
			System.out.println(t);
			
		}}
}}

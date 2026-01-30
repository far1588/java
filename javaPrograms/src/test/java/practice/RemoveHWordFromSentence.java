package practice;

import java.util.LinkedHashSet;
import java.util.TreeSet;

public class RemoveHWordFromSentence {

	public static void main(String[] args) {

		String s="horse is brown in colour and horse hair is brown";
	String	[]st=s.split(" ");
	String r="";
	
	for(int i=0;i<st.length;i++) {
		if(!st[i].toLowerCase().contains("n")) {
			r=r+st[i]+" ";
		}
	}
	System.out.println("Actual String:- "+ s);
	System.out.println(" ");
	System.out.println("Modified String:- "+ r);

	}}

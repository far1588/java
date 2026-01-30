package ey;

import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.TreeSet;

public class NumberPanagram {

	public static void main(String[] args) {
		String s="1234567890";
	String[]	str=s.split(" ");
	
		TreeSet set=new TreeSet();
		for(int i=0;i<str.length;i++) {
			
		char ch = str[i];
	if(ch>='0' && ch<='9') {
		set.add(ch);
		System.out.println(set);
	}
	if(set.size()==10) {
		System.out.print("it is pal");
	}else {
		System.out.println("it is not pal");
	}
		}

	}

}

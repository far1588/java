package stringsforaword;

import java.util.Arrays;
import java.util.HashSet;

public class AllPossibleSubStrings {

	public static void main(String[] args) {

		String s="farheen";
		HashSet<Character> set= new HashSet();
		for(int i=0;i<s.length();i++) {
			for(int j=i+1;j<s.length();j++) {
			char	ch=s.charAt(i);
				System.out.println(s.substring(i,j));
		
			}
			
		}}
	}



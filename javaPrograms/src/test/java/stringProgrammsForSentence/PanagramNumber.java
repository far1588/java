package stringProgrammsForSentence;

import java.util.HashSet;

public class PanagramNumber {

	public static void main(String[] args) {
		String s="1234567890jkhgd";
		HashSet set=new HashSet();
		for(int i=0;i<s.length();i++) {
		char	ch=s.charAt(i);
		if(Character.isDigit(ch)) {
			set.add(ch);
		}}
		if(set.size()==10) {
			System.out.println(set+" ----IT IS PANA");
		}else {
			System.out.println("it not");
		}
		}
		
		

	}



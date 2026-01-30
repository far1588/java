package stringProgrammsForSentence;

import java.util.HashSet;

public class Panagram {

	public static void main(String[] args) {
		String s="The quick brown fox jumps over the lazy dog";
	   String s1=s.toLowerCase();
	   //System.out.println(s1);
	   HashSet set=new HashSet();
	   for(int i=0;i<s1.length();i++) {
		  char ch=s1.charAt(i);
		  
		  if(Character.isAlphabetic(ch)) {
			  set.add(ch);
		  }
	   }
		  if(set.size()==26) {
			  System.out.println(s +" ----is a panagram");
		  }else {
			  System.out.println(s +"----- is not a panagram");
		  }
			  
	   }

	}



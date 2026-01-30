package stringsforaword;

import java.util.Arrays;

public class Anagram {

	public static void main(String[] args) {

		String s1="Dear";
		String s2="read";
		 if(s1.length()==s2.length())
		 {
			char[] ch=s1.toLowerCase().toCharArray();
			char[] ch1=s2.toLowerCase().toCharArray();
			
			Arrays.sort(ch);
			Arrays.sort(ch1);
			
			if(Arrays.equals(ch,ch1)) {
				System.out.println("anagram");
			}
			else {
				System.out.println("not anangram");
			}
			
		 }
		 else {
			 System.out.println("not anagram");
		}
	}

}

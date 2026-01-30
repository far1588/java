package stringsforaword;

import java.util.LinkedHashMap;

public class Occurrence {

	public static void main(String[] args) {
		String s="aaabbbcccab";
		LinkedHashMap<Character, Integer> hash=new LinkedHashMap();
		//System.out.println(hash);
		for(int i=0;i<=s.length()-1;i++) {
		   char	ch=s.charAt(i);
		   //System.out.print(ch);
		   if(hash.containsKey(ch)) {
			   hash.put(ch, hash.get(ch)+1);
		   }
		   else {
			   hash.put(ch,1);
		   }
		}
		   System.out.println(hash);
		
	}

}

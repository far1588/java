package stringsforaword;

import java.util.LinkedHashSet;

public class RemoveDuplicate {
public static void main(String[] args) {
	String s="aabbxc";
	LinkedHashSet set=new LinkedHashSet();
	for(int i=0;i<=s.length()-1;i++) {
		set.add(s.charAt(i));
	}
	System.out.println(set);
}
}

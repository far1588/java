package stringProgrammsForSentence;

import java.util.LinkedHashMap;

import java.util.LinkedHashSet;
import java.util.Map.Entry;

public class PrintOnlyDuplicates {

	public static void main(String[] args) {

		String s="My name is My name is Sumanth";
		String[] str=s.split(" ");
LinkedHashMap<String,Integer> hash=new LinkedHashMap();

for(int i=0;i<str.length;i++) {
String	s1=str[i];
	if(hash.containsKey(s1)) {
		hash.put(s1, hash.get(s1)+1);
	}
	else {
		hash.put(s1, 1);
	}	
}
for(Entry<String,Integer> map:hash.entrySet()) {
	if(map.getValue()>1) {
		System.out.print(map.getKey()+" ");
	}
}
	}

}

package ey;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map.Entry;

public class RemoveDuplicatesString {
	//reverse particular word in a sentence
			//swap first and last
			//max and min
			//get first chara
			//panagram
			//vowel
			//sep num,alp,spl
			//string palin
			//number panagram

	public static void main(String[] args) {
		String s="Hi Hello Hi I am Masiha";
		String[] a = s.split(" ");
		LinkedHashMap<String,Integer> hash=new LinkedHashMap();
		for(int i=0;i<a.length;i++) {
		String	ch=a[i];
		if(hash.containsKey(ch)) {
			hash.put(ch,hash.get(ch)+1);
		}else {
			hash.put(ch, 1);
		}
		}
		for(Entry<String,Integer> map:hash.entrySet()) {
			if(map.getValue()>=1) {
				System.out.print(map.getKey()+" ");
			}
		}
	}

}

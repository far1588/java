package ey;

public class FindFirstLetterOfEachWordInASentence {

	public static void main(String[] args) {
		String s="my name is masiha";
		String[] str = s.split(" ");
		for(int i=0;i<str.length;i++) {
		String	s1=str[i];
		System.out.print(Character.toUpperCase(s1.charAt(0))+" ");
		}
	}
}

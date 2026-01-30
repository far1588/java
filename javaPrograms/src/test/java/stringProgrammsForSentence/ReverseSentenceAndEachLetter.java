package stringProgrammsForSentence;

public class ReverseSentenceAndEachLetter {

	public static void main(String[] args) {

		String s="my is masiha";
		String[] word = s.split(" ");
        String reverseString="";
		for(String w:word) {
			String reverwords="";
			for(int i=w.length()-1;i>=0;i--) {
				reverwords=reverwords+w.charAt(i);
			}
			reverseString=reverseString+reverwords+" ";
		}
		System.out.println(reverseString);
	}

}

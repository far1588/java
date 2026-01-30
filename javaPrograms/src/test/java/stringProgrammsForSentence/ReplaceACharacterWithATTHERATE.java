package stringProgrammsForSentence;

public class ReplaceACharacterWithATTHERATE {

	public static void main(String[] args) {
		String s="I am beautifull";
		String s1 = s.toLowerCase();
		String []str=s1.split(" ");
		for(int i=0;i<str.length;i++) {
		String ss = str[i];
				System.out.print(ss.replace('a','@')+" ");
				}
				
			}
				
			}
		

	
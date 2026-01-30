package stringProgrammsForSentence;

public class ConvertInitialLetterOfEachWordToUpperCase {

	public static void main(String[] args) {
		String s="india champion";
		String[] str=s.split(" ");//contains address of the string
		//System.out.println(str);
		for(int i =0;i<=str.length-1;i++) {
		String	s1=str[i];
		//System.out.print(s1+" ");
	System.out.print(Character.toUpperCase(s1.charAt(0))+s1.substring(1)+" ");
	//System.out.println(Character.toUpperCase(s1.charAt(0)+s1.charAt(1))+s1.substring(2)+" ");
		}

	}

}

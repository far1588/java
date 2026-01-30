package stringProgrammsForSentence;

public class ReverseSequenceOfEachWord {

	public static void main(String[] args) {
	    String s="I am a Student";
	  String[] str=s.split(" ");
  for(int i=str.length-1;i>=0;i--)
	  
	  {
		  System.out.print(str[i]+" ");
	}
	  

}
}
package ey;

public class ReverseSentenceAndWord {

	public static void main(String[] args) {

		String s="Hi Hello Welcome";
		String[] st=s.split(" ");
		//reverse a sentence
		//for(int i=0;i<st.length;i++) {
		for(int i=st.length-1;i>=0;i--) {
		String str=st[i];
		//System.out.println(str);
		//reverse a word/char
	 for(int j=str.length()-1;j>=0;j--) {
		 System.out.print(str.charAt(j));
	 }
	 System.out.print(" ");
		}
		}
	}

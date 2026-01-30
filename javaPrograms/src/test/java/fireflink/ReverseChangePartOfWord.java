package fireflink;

public class ReverseChangePartOfWord {
	//goodby
	//doogby
	public static void main(String[] args) {
		String s = "goodhello";
	     String rev = "";
	     String result = "";

	     int halfLength = s.length() / 2;

	     // Reverse the first half using a loop
	     for(int i = halfLength - 1; i >= 0; i--) {
	         rev += s.charAt(i);
	     }

	     // Append the rest of the string as-is
	     for(int i = halfLength; i < s.length(); i++) {
	         rev += s.charAt(i);
	     }

	     result = rev;
	     System.out.println("Output: " + result);  // Output: dooghello
	 }
	}

	
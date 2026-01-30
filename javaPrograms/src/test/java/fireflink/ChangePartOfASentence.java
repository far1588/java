package fireflink;

import org.openqa.selenium.WebDriver;

public class ChangePartOfASentence {
//goodby
//doogby	
	public static void main(String[] args) {
	String s="goodhello";
String	s1=s.substring(0, 4);
String sec=s.substring(4);
String result="";


	for(int i=s1.length()-1;i>=0;i--) {
char	ch=	s1.charAt(i);
		  result += ch;  // build the reversed part
    }

    result += sec; // append the remaining part
    System.out.println(result); 
	}

}

package stringsforaword;

public class StringPrintNumbersAndADDOddNums {

	public static void main(String[] args) {

		String s="24356fg345";
		//int digit=0;
		int sum=0;
		for(int i=0;i<s.length();i++) {
		char	ch=s.charAt(i);
		if(ch>='0' && ch<='9') {
			 int digit=ch-'0';
			System.out.println(digit);
			if(digit%2!=0) {
				sum=sum+digit;
			}
		}
		}
		System.out.println(sum);
		}
}
	

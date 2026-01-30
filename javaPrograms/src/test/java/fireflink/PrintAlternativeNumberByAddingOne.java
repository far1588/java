package fireflink;

public class PrintAlternativeNumberByAddingOne {

	public static void main(String[] args) {
		int [] a= {1,2,3,4,5,6,7,8};
		for(int i=0;i<a.length;i=i+2) {
			int alt = a[i]+1;
			System.out.println(alt);
		}

	}

}

package assign;

public class MinimumAndMaxNum {

	public static void main(String[] args) {
		int[] a= {6,2,5};
		int fmin=a[0];
		for(int i=0;i<a.length;i++) {
			if(fmin>a[i]) {
				fmin=a[i];
			}
			
		}
		System.out.println(fmin);

	}

}

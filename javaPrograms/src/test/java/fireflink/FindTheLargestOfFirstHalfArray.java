package fireflink;

public class FindTheLargestOfFirstHalfArray {

	public static void main(String[] args) {
		int []a= {1,2,3,5,6,7};
		int max=a[0];
		for(int i=0;i<a.length/2;i++) {
			int firsthalf = a[i];
			System.out.print(firsthalf);
			System.out.println();
			if(firsthalf>max) {
				max=firsthalf;
			}
		}
 System.out.println(max);
	}

}

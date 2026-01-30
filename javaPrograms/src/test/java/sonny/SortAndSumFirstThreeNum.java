package sonny;

public class SortAndSumFirstThreeNum {

	public static void main(String[] args) {

		int[] a= {5,2,4,10,3};
		for(int i=0;i<a.length;i++) {
			for(int j=i+1;j<a.length;j++) {
				if(a[i]>a[j]) {
				int temp=a[i];
				a[i]=a[j];
				a[j]=temp;
			}
			
		}
		}
		int sum=0;
		for(int k=0;k<a.length;k++) {
			System.out.print(a[k]+" ");
			
		}
		System.out.println();
		for(int i=0;i<3;i++) {
			
			 sum=sum+a[i];
		}
	
		System.out.println(sum);
		}
}


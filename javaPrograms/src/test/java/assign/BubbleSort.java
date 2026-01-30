package assign;

public class BubbleSort {

	public static void main(String[] args) {
		int[] a= {5,2,4};
		for(int i=0;i<a.length;i++) {
			for(int j=i+1;j<a.length;j++) {
				if(a[i]>a[j]) {
				int temp=a[i];
				a[i]=a[j];
				a[j]=temp;
			}
			
		}
			
	}
		int sum=1;
		for(int k=0;k<a.length;k++)
		{
			sum=sum+a[k];
		}
		System.out.println(sum);
	}}

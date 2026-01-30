package assign;

public class AddTwoArrays {

	public static void main(String[] args) {
		int[] a= {5,4,3};
		int[] b= {7,9,1,9};
		int length=a.length;//assum its length is lager than b[]
		if(a.length<b.length)
		{
			length=b.length;
		}
		for(int i=0;i<length;i++)
		{
			try {
				System.out.print(a[i]+b[i]+" ");
			} catch (Exception e) {
				if(a.length<b.length)
			     {
					System.out.print(b[i]);
				}else{
					System.out.print(a[i]);
				}
			}
		}
	}
}

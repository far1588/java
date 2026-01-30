package fireflink;

public class MergeTwoArrays {

	public static void main(String[] args) {
		int []a= {1,2,9};
		int []b= {5,8,3};
		int [] res=new int [a.length+b.length];
		
		for(int i=0;i<a.length;i++) {
			res[i]=a[i];
		}
		for(int j=0;j<b.length;j++) {
			res[a.length+j]=b[j];
		}
		for(int k=0;k<res.length;k++) {
			//System.out.print(res[k]+" ");
		}
		for(int i=0;i<res.length;i++) {
			for(int j=i+1;j<res.length;j++) {
				if(res[i]>res[j]) {
					int temp=res[i];
					res[i]=res[j];
					res[j]=temp;
				}}
			}
			for(int l=0;l<res.length;l++) {
				System.out.print(res[l]+" ");
			
		}
		
	}

}

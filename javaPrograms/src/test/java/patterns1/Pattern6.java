package patterns1;

public class Pattern6 {

	public static void main(String[] args) {
		int row=4;
		for(int i=1;i<=row;i++) {
			int k=1;
			for(int j=1;j<=row;j++) {
				if((i+j)>=(row+1)) {
					System.out.print((k++)+"");
				}else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}

	}

}

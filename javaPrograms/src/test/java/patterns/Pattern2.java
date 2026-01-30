package patterns;

public class Pattern2 {

	public static void main(String[] args) 
	{
		//*
		//* *
		//* * *
		//* * * *
		//* * * * *
		int n=5;
		for(int i=1;i<=n;i++)
			//  i=1 1<=5t
			//  i=2 2<=5t
			//  i=3 3<=5t
		{
			for(int j=1;j<=i;j++)
				//  j=1 1<=3t
				//  j=2 2<=2t
				//  j=3 3<=2f
			{
				System.out.print("* ");//*
				                       //* *
				                       //* * *-
			}
			System.out.println();
		}
	}
}
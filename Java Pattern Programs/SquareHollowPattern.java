import java.util.*;
public class SquareHollowPattern
{
	public static void main (String []args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("enter row and column no : ");
		int rc = sc.nextInt();
		
		for(int r=1;r<=rc;r++)  // row 
		{
			for(int c=1;c<=rc;c++)  // column 
			{
				if(r==1 || c==1 || r==rc || c==rc)
				{
					System.out.print(" * ");
				}
				else
				{
					System.out.print("   ");
				}
			}
			System.out.print("\n");
		}
		
	}
}
// Q... Space then Pattern
/*
             *
          *  *
       *  *  *
    *  *  *  *
 *  *  *  *  *
 
*/
import java.util.*;

public class SpaceThenPattern
{
    public static void main (String [] args)
	{
		Scanner sc = new Scanner (System.in);
		System.out.print("Enter row and column numbers : ");
		int rc = sc.nextInt();
		
		for( int row=1;row<=rc;row++)
		{
			for(int col=1;col<=rc-row;col++)
			{
				System.out.print("   ");
 			}
			for(int j=1;j<=row ;j++)
			{
				System.out.print(" * ");
			}
			System.out.print("\n");
		}
	}

}
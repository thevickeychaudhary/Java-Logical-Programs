
import java.util.*;

public class NumberTriangular
{
	public static void main(String []args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter row no : ");
		int row = sc.nextInt();
		System.out.print("Enter column no : ");
		int col = sc.nextInt();
		
		for(int r=1;r<=row;r++) // row
		{
			for(int c=1;c<=col;c++) // column 
			{
				if(r+c== 5 || r+c==7 || r+c==9 || r+c==11 )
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
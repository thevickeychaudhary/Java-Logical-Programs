// A number is called an Automorphic number if and only if its square ends in the same digits as the number itself.
// Examples: Example 1: Input Format: N = 76 Result: Automorphic Number Explanation: Calculating 76 * 76 gives 5776,
// it ends with the given number.

import java.util.*;

public class AutomorphicNumber
{
    public static void main(String []args)
	{
		System.out.print("Enter a number : ");
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		
		int sqr = num*num;
		int c=0,l=0;
		
		while(num>0)
		{
			int d1=num%10;
			int s1=sqr%10;
			if(d1==s1)
			{
				c++;
			}
			num=num/10;
			sqr=sqr/10;
			l++;
		}
		if(l==c)
		{
			System.out.println("It is a Automorphic Number");
		}
		else
		{
			System.out.println(" not  a Automorphic Number");
		}
		
	}
}
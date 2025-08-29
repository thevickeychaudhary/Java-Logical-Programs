

// A number is said to be a Spy number if the sum of all the digits is equal to the product of all digits.
// ex .  22 is spy number because 2+2 = 2*2

import java.util.*;

public class SpyNumber
{
	public static void main(String []args)
	{
		System.out.print("Enter a number : ");
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		int add=0,prod=1;
		
		while(num>0)
		{
			int n1 = num%10;
			add = add+n1;
			prod = prod*n1;
			num=num/10;
		}
		if(add==prod)
		{
			System.out.println("It is Spy Number");
		}
		else
		{
			System.out.println("It Not Spy Number");
		}
		
		
	}
}
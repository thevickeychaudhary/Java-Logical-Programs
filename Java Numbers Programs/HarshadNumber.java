// A number is said to be the Harshad number if it is divisible by the sum of its digit.
// For example, if number is 156, then sum of its digit will be 1 + 5 + 6 = 12. Since 156 is divisible by 12.

import java.util.*;

public class HarshadNumber
{
	public static void main(String []args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number : ");
		int num = sc.nextInt();
		int num1 =num, sum=0;
		
		while(num>0)
		{
			int digit=num%10;
			sum=sum+digit;
			num=num/10;
		}
		if(num1%sum==0)
		{
			System.out.println(num1+" is Harshad Number");
		}
		else
		{
			System.out.println(num1+" not a Harshad Number");
		}	
	}
}
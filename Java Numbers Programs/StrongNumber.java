// A strong number is a number whose sum of the factorial of its digits is equal to the original number.
// For example, 145 is a strong number because 1! + 4! + 5! = 1 + 24 + 120 = 145

import java.util.*;
public class StrongNumber
{
	public static void main(String []args)
	{
		int sum=0;
		System.out.print("Enter a number : ");
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		int num1 = num;
		
		while(num>0)
		{
			int digit = num%10;
			
			int fact = 1;
			for(int i=digit;i>0;i--)
			{
				fact=fact*i;	
		    }
			sum=sum+fact;
			num=num/10;
		}
		
		if(num1==sum)
		{
			System.out.println(num1+" is Perfect Number");
		}
		else
		{
		    System.out.println(num1+" Not Perfect Number");	
		}
	}
}
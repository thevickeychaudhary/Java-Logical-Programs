//  sum of divisors like 6 have 1,2,3 divisor sum is  = 6 it is a perfect number 
//  6, 28,496 is perfect number


import java.util.*;
public class PerfectNumber
{
	public static void main(String []args)
	{   
		int sum=0,fact=1;
		System.out.print("Enter a number : ");
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		
		
	    for(int i=1;i<=num/2;i++)
		{
			if(num%i==0)
			{
				sum=sum+i;
			}
		}
		
		if(num==sum)
		{
			System.out.println(num+" is a Perfect Number");
		}
		else 
		{
		   System.out.println(num+" is not  a Perfect Number");	
		}
		
		
		
		
	}
}
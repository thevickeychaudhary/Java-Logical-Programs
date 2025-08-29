import java.util.*;

public class PalindromeNumber
{
	public static void main(String []args)
	{   
		int reverse = 0,digit;
	    Scanner sc = new Scanner (System.in);
		System.out.print("Enter a number : ");
		int num = sc.nextInt();
		int num1=num;
		
		while(num > 0)
		{
		  digit = num%10;
		  reverse = reverse*10+digit;
		  num=num/10;
		}
	
		if(reverse == num1)
		{
		    System.out.println(num1+" is a Palindrome number");
		}
		else
		{
			System.out.println(num1+" is not a Palindrome number");
		}
	}
}
import java.util.*;

public class primecrore
{
    public static void main (String [] args)
	{
		long count = 0,i;
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number : ");
		int num = sc.nextInt();
		
		
		
		for(long j=2;j<=num;j++)
		{
			for( i=2;i<=j;i++)
				{  
				      if(j%i==0)
				      {
				    	break;
				      }
				}
					  if(j==i)
					{
						  count++;
						
				    }
	    }
				System.out.println(count);
					
		}	
		
			  
}
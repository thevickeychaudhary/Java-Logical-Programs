import java.util.*;
public class PrimeNumberCount 
{
   public static void main(String args[])
   {
      long count = 0,i,j ;
      Scanner sc = new Scanner(System.in);
      System.out.print("Enter a number :");
      int num = sc.nextInt();

      for(i=2;i<=num;i++)
      {
        for(j=2;j<=i;j++)
        {
            if(i%j==0)
            {
                break;
            }     
        }
        if(i==j)
            {
                count++;
            }
      }
      System.out.print("Prime numbers upto "+num+" is "+count);
   }    
}

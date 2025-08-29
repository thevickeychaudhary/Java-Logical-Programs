import java.util.*;

public class NumberIncreasingPyramid
{
    public static void main (String args[])
    {
       Scanner sc = new Scanner(System.in);
       System.out.print("Enter your number :");
       int r = sc.nextInt();

         for(int i= 1;i<=r;i++)
         {
            int a=1;
            for(int j=1;j<=i;j++)
            {
             System.out.print(a+" ");
             a++;
            }
            System.out.println();
         }
    }     
}

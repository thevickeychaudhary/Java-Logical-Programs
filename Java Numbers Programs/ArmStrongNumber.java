// 153 is arm strong number beacuse the power of digit sum ==  number  

import java.util.*;
import java.math.*;
public class ArmStrongNumber 
{
    public static void main(String []args)
    {    
         double sum=0;
		 int c=0;
         Scanner sc = new Scanner(System.in);
         System.out.print("enter a number : ");
         int num1 = sc.nextInt();
         int num=num1;
		 int num3=num;
         
          while (num>0) 
          {
            int num2=num%10;
                   num=num/10;
                c++;              
          }
        // System.out.println(" c value is " +c);

         while (num1>0)
        {
           int n1 = num1%10;
           sum = (int)sum+Math.pow(n1,c);  
           num1=num1/10;
          // System.out.println(sum);
         }
		 
		if(num3==sum)
         {
            System.out.println(num3+" is a ArmStrong number");
         }
         else 
         {
            System.out.println(num3+" is not a ArmStrong number");
         }

    }
}

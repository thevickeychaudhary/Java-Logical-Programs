
// Software Service    : output = o 

import java.util.*;

public class FirstNonRepeatCharString 
{
     public static void main(String args[])
     { 
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Your String :  ");
        String str = sc.nextLine();

        for(int i=0;i<=str.length()-1;i++)
        {
            for(int j=1;j<=str.length()-1;j++)
            {
                if(str.charAt(i)==str.charAt(j))
                {
                    System.out.print(str.charAt(i));
                    break;
                }
            }
        }
     }
}

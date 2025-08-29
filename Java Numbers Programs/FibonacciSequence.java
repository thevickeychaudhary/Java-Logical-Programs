import java.util.*;

public class FibonacciSequence
{
   public static void main(String[]args)
   { 
       int fib = 0,n1=1,n2=0;
       Scanner sc = new Scanner(System.in);
       System.out.print("Enter the number : ");  
       int num = sc.nextInt();
    
        System.out.println("The Fibonacci Sequence upto "+num+" are following : ");
        for(int i=0;i<=num;i++)
        {
          System.out.print(fib+" ");
           fib=n1+n2;
           n1=n2;
           n2=fib;
        }
    }

}

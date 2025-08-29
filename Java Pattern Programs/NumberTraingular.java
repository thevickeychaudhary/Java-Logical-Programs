import java.util.*;

public class NumberTraingular
{
   public static void main(String args[])
   {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter roe number :");
    int row = sc.nextInt();
    System.out.println("Enter Column number :");
    int col = sc.nextInt();
    
    for(int r=1;r<=row;r++)
    {
        for(int c=1;c<=col;c++)
        {
            
            if(c+r==0 || c-r==0 || r+c==row+1 || r-c==row-1 || c+r==col+1 || c-r==col-1 || r+c==col+row+1 || r-c==col-row+1)
            // if(r+c==5 || r+c==7 || r+c==9 || r+c==11 )
            // if(r+c==row+1 || r-c==row-1 || c+r   == col+1 || c-r==col-1 || r+c==col+row+1 || r-c==col-row+1)
            // if(r+c==5 || r+c==7 || r+c==9 || r+c==11 )
            // if(r+c==row+1 || r-c==row-1 || c+r   == col+1 || c-r==col-1 || r+c==col+row+1 || r-c==col-row+1)
            {
                System.out.print("* ");
            }
            else
            {
                System.out.print(" ");
            }
        }
        System.out.println();
    }

   }    
}

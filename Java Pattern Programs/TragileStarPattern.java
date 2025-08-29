import java.util.Scanner;

public class TragileStarPattern
{
   public static void main(String[] args)
{
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter row number : ");
    int row = sc.nextInt();
    
    for(int r=1;r<row;r++)
    {
        for(int j=1;j<=row;j++)
        {
           if(j+r>=row+1)
           {
            System.out.print("*");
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

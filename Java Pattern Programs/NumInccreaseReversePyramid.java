import java.util.*;


public class NumInccreaseReversePyramid 
{
public static void main (String args[])
{
   Scanner sc = new Scanner(System.in);
   System.out.print("Enter the row number : ");
   int row = sc.nextInt();
   System.out.print("Enter the number of column :");
   int col = sc.nextInt();
   int r,c;

   for( r=1;r<=row;r++)
   {
     //int num=r;
      for( c=1;c<=col;c++)
      {
        System.out.print(c+" ");
      }
      col--;
      System.out.println();


}
}
}
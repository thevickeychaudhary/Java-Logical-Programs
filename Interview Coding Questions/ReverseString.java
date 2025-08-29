
public class ReverseString
{
   public static void main(String args[])
   {
    String s = "Nacre";
    int k = s.length();
    System.out.println(k);
    for(int i=k-1;i>=0;i--)
    {
        System.err.print(s.charAt(i));
        
    }
   }
} 

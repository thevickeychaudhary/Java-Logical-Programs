

public class StringBufferDemo
{
	public static void main (String args[])
	{
		StringBuffer sb = new StringBuffer("abc");
		sb.append("xyz");
		System.out.println(sb);
		
		StringBuffer sc=new StringBuffer("");
        System.out.println(sc.capacity());
        sc.append("aaaaaaaaaaaaaaaaa");
        System.out.println(sc.capacity());
			
	}
}
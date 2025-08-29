
public class CharSequence1 
{
public static void m1(CharSequence s)
{
	System.out.println("main");
}
public static void main(String[] args) {
String s1=new String();
StringBuffer s2=new StringBuffer();
StringBuilder s3= new StringBuilder();

CharSequence1.m1(s1);
CharSequence1.m1(s2);
CharSequence1.m1(s3);
}
}

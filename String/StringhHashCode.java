class StringhHashCode 
{
	public static void main(String[] args) {
String s1="abc";
String s2="abc";
String s3=new String("abc");
System.out.println(s1.hashCode());
System.out.println(s2.hashCode());
System.out.println(s3.hashCode());
// String class hashCode() method generating hashCode
// for String, by using below logic.
int hash=0;
for(int i=0;i<s3.length();i++)
{
hash=(31*hash)+s3.charAt(i);
}
System.out.println(hash);
}

}

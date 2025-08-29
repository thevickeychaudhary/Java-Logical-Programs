class HashCodeIdentify 
{
	public static void main(String[] args) {
String s1 = "abc";
String s2 = "abc";
String s3 = new String("abc");
System.out.println(System.identityHashCode(s1));
System.out.println(System.identityHashCode(s2));
System.out.println(System.identityHashCode(s3));
System.out.println(System.identityHashCode(s1) ==
System.identityHashCode(s2));
System.out.println(System.identityHashCode(s1) ==
System.identityHashCode(s3));
}

}

class PalindromeString 
{
	public static void main(String[] args) 
	{
		String s = "madaM";
		s = s.toLowerCase();
		
		int l = s.length()-1;
		boolean flag = true;
		 for(int i=0;i<l;i++)
		{
			 if(s.charAt(i)!=s.charAt(l))
			{
				 flag = false;
				 break;
			}
			--l;
		}
		
		if(flag)
		{
			System.out.println("palindrome");
		}
			
			 else
		{
			System.out.println(" not palindrome");	 
		}
	}
}

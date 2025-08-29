



public class  StringBufferAndStringBuiderPerformance
{
	public static void main(String[] args) 
	{
		StringBuffer s1 = new StringBuffer();
		StringBuilder s2 = new StringBuilder();
		long time1,time2;
		
		time1 = System.nanoTime();
		
		for(int i = 1; i<=10000; i++)
		{
			s1.append(1);
			
		}	
		time2 = System.nanoTime();
		
		System.out.println(time2-time1);
		
		time1 = System.nanoTime();
		
		for(int i = 1; i<=10000; i++)
		{
			s2.append(1);
			
		}
		time2 = System.nanoTime();
		System.out.println(time2-time1);
		
	}
}

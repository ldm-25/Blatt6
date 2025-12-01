package h2;

public class H2_main 
{

	
	public static void main (String args[])
	{
		//int[]a= {4,3,2,2};
		//int[]b = {4,3,2,2};
		
		//compareArrays(a,b);
	}
	
	
	public static boolean compareArrays(int[] a, int[] b)
	{
		
		int i;
		
		if(a.length==b.length) 
		{
			
			

			for(i=0;i<a.length;i++)
			{
				if(a[i]!=b[i])
				{
					//System.out.println("falsch");
				
					return false;
				}
			}
			
			
			}
			
		//System.out.println("richtig");
			return true;
		
	}
	

}

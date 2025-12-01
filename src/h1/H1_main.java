package h1;

public class H1_main 
{
	

	public static void main(String[] args)
	{
		//compareArraysVal();
	}
	
	public static boolean compareArraysVal ()
	{
		int i;
		i=0;
		
		int [] a = {1,2,3,4};
		int [] b = {4,3,2,1};
		
		for(i=0; i<a.length; i++)
		{
			if(b[b.length-1-i]!=a[i])
			{
				//System.out.println("falsch");
				return false;
			}
			
		}
		//System.out.print("richtig");
		
		return true;
		
	}

}

package h3;

public class H3_main 
{
	
	public static void main (String args[])
	{
		//int[]a= {3,2,2,4,8};
		//int[]b = {4,3,8,2,2};
		
		//compareArrays(a,b);
	}
	
	
	public static boolean compareArrays(int[] a, int[] b)
	{
		
		int i, j, minIndex;
		
		if(a.length==b.length) 
		{
			
			for (i = 0; i < a.length - 1; i++) 
			{
			 minIndex = i;

			    for (j = i + 1; j < a.length; j++) 
			    {
			        if (a[j] < a[minIndex]) 
			        {
			            minIndex = j;
			        }
			    }

			    int temp = a[minIndex];
			    a[minIndex] = a[i];
			    a[i] = temp;
			}
			
			
			for (i = 0; i < b.length - 1; i++) 
			{
			 minIndex = i;

			    for (j = i + 1; j < b.length; j++) 
			    {
			        if (b[j] < b[minIndex]) 
			        {
			            minIndex = j;
			        }
			    }

			    int temp = b[minIndex];
			    b[minIndex] = b[i];
			    b[i] = temp;
			}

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

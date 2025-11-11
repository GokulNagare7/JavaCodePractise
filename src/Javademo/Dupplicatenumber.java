package Javademo;

public class Dupplicatenumber 
{
	public static void main(String[] args) 
	{
		int []arr= {1,2,3,5,5,4,8,6,4,88,4,2};
		System.out.println("Duplicate Numers Are: ");
		for(int i=0;i<arr.length;i++)
		{
			for(int j=i+1;j<arr.length;j++)
			{
				if(arr[i]==arr[j])
				{
					System.out.println(i);
				}
			}
		}
		
	}

}

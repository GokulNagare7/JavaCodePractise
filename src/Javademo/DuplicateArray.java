package Javademo;

import java.lang.reflect.Array;

public class DuplicateArray 
{
	public static void main(String[] args) 
	{
		int[] arr= {1,2,3,1,5,6,7,8,4,7};
		System.out.println("Duplicate Elements in the array is: ");
		
		for(int i=0;i<arr.length;i++)
		{
			for(int j = i+1;j<arr.length;j++)
			{
				if(arr[i]==arr[j])
				{
					System.out.println(arr[i]);
				}
			}
		}
		
		
	}

}

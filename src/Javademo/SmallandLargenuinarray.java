package Javademo;

public class SmallandLargenuinarray {

	public static void main(String[] args)
	{
		int[] arr= {425,25,35258,5128524,53224,568825,686852,741,852,963};
		int Large =arr[0];
		int Small = arr[0];
		
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]> Large)
			{
				Large =arr[i];
			}

			if(arr[i]< Small)
			{
				Small =arr[i];
			}
			
		}
		System.out.println("Laregst Number in the Array is:"+Large);
		System.out.println("Smallest Number in the Array is:"+Small);
		

	}

}

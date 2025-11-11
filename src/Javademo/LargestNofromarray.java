package Javademo;

public class LargestNofromarray 
{
	public static void main(String[] args) {
		
		int[] arr= {20,25,15,35,10255};
		int max=arr[0];
		for(int i=1;i<arr.length;i++)
		{
			if(arr[i]>max)
{
	max=arr[i];
}
		}
		System.out.println("Largest no is in tha array is :"+max);
		
		
	}

}

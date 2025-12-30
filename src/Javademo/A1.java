package Javademo;

public class A1 {

	public static void main(String[] args) {
		int[] arr = {1,11,2,12,1,2,3,5,4};
		System.out.println("Duplicate Elements are ");
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;i< arr.length;j++)
			{
				if(arr[i] ==arr[j]) 
				{
					System.out.println(arr[i]);
				}
			}
		}
	}

}

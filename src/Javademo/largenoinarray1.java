package Javademo;

import java.util.Arrays;

public class largenoinarray1
{
	public static void main(String[] args) {
		 
		int []arr= {10,20,30,5,06,54};
		
		Arrays.sort(arr);
		System.out.println("Largest no is :"+ arr[arr.length-1]);

		System.out.println("Largest no is :"+ arr[arr.length-4]);
	}

}

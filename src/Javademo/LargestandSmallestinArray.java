package Javademo;

public class LargestandSmallestinArray
{
 public static void main(String[] args) {
	 int[] numbers = {25,5,56,47,65,7,58};
	 
	 int large =numbers[0];
	 int small =numbers[0];
	 
	 for(int i=0;i<numbers.length;i++)
	 {
		 if(numbers[i]> large)
		 {
			 large = numbers[i];
		 }
		 if(numbers[i]< small)
		 {
			 small =numbers[i];
		 }
	 }
	 System.out.println("Largest number from Array :"+large);
	 System.out.println("Smallest Number from Array :"+small);
	 
}
}

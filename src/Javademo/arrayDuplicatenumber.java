package Javademo;
import java.lang.reflect.Array;

public class arrayDuplicatenumber {

	public static void main(String[] args) {

	    int[] arr = {15, 35, 15, 25, 48, 15, 356};
	    System.out.println("Duplicate Numbers Are:");

	    for (int i = 0; i < arr.length; i++) {
	        for (int j = i + 1; j < arr.length; j++) {
	            if (arr[i] == arr[j]) {
	                System.out.println(arr[i]); 
	            }
	        }
	    }
	}

	}


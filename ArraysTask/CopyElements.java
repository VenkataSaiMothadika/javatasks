package ArraysTask;

import java.util.Scanner;

public class CopyElements {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number of elements : ");
		int size = sc.nextInt();
		int arr[] = new int[size];
		System.out.println("Enter "+ size + " elements : ");
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt();
		}
		
		int arr2[] = new int[size];
		for(int i=0;i<arr.length;i++) {
			arr2[i] = arr[i];
		}
		System.out.println("Elements Copied to new array : ");
        for(int elements : arr2) {
        	System.out.print(elements + " ");
        }
	}

}

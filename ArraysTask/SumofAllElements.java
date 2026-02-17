package ArraysTask;

import java.util.Scanner;

public class SumofAllElements {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number of elements : ");
		int size = sc.nextInt();
		int arr[] = new int[size];
		System.out.println("Enter "+ size + " elements : ");
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt();
		}
		int sum=0;
		for(int element : arr) {
			sum+=element;
		}
		System.out.println("Sum of array elements = " +sum);
		sc.close();

	}

}

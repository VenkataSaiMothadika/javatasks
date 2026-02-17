package ArraysTask;

import java.util.Scanner;

public class Evenorodd {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number of elements : ");
		int size = sc.nextInt();
		int arr[] = new int[size];
		System.out.println("Enter "+ size + " elements : ");
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt();
		}
		
		int evencount=0;
		int oddcount=0;
		for(int elements : arr) {
			if(elements%2==0) {
				evencount++;
			} else {
				oddcount++;
			}
		}
		System.out.println("Even Count = "+evencount);
		System.out.println("Odd count = "+oddcount);
		
		sc.close();

	}

}

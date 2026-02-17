package ArraysTask;

import java.util.Scanner;

public class SearchElement {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number of elements : ");
		int size = sc.nextInt();
		int arr[] = new int[size];
		System.out.println("Enter "+ size + " elements : ");
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt();
		}
		
		System.out.println("Enter element to search : ");
		int searchelement = sc.nextInt();
		
		for(int i=0;i<size;i++) {
			if(searchelement==arr[i]) {
				System.out.println("Element found at position : " + i);
			}
		}

		sc.close();
	}

}

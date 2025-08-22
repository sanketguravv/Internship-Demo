import java.util.Arrays;
import java.util.Scanner;

public class ArraysRotated {
    public static void main(String[] args) {
        // 44. Write a java program to Rotate an array ‘k’ times backward.(right-rotate) 
		int [] arr = {1,2,3,4,5};
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number of times Array :"+Arrays.toString(arr)+" should be rotated : ");
		int k=sc.nextInt();
		System.out.println(RotateArray(arr,k)); 
		sc.close();
    }
    public static String RotateArray(int [] arr, int k) {
		for(int i=0;i<k;i++) {
			int temp = arr[arr.length-1];
			for(int j=1;j<arr.length;j++) {
				arr[arr.length-j]=arr[arr.length-(j+1)];
			}
			arr[0]=temp;
		}
		return Arrays.toString(arr);
    }
}
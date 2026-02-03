package Programs;

import java.util.Scanner;

public class FabonacciSeries {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number of terms:");
		int 
		first=0,second=1,next;
		System.out.println("Fabanocci series number is: ");
		int num=sc.nextInt();
		for(int i=1;i<=num;i++) {
			System.out.println(first + "");
			next = first + second;
			second= next;
			first=second;
		}
		sc.close();
	}
	
}

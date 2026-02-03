package Programs;

import java.util.Scanner;

public class EvenOrOddNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Nmber: ");
		int n=sc.nextInt();
		if(n % 2 ==0)
		{
			System.out.println("Given nuber is even");
		}else {
			System.out.println("Given number is Odd");
			
		}
		sc.close();
		}

}

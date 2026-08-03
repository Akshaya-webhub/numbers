package Test;

import java.util.Scanner;

public class SumNaturalNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);

	        System.out.print("Enter a Number : ");
	        int n = sc.nextInt();

	        int sum = 0;
	        int i = 1;

	        while (i <= n) {
	            sum = sum + i;
	            i++;
	        }

	        System.out.println("Sum = " + sum);

	        sc.close();
	}
}
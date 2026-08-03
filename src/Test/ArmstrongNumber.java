package Test;

import java.util.Scanner;

public class ArmstrongNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter a Number : ");
        int n = sc.nextInt();

        int temp = n;
        int sum = 0;

        while (temp > 0) {

            int digit = temp % 10;
            sum = sum + (digit * digit * digit);
            temp = temp / 10;

        }

        if (sum == n)
            System.out.println(n + " is an Armstrong Number");
        else
            System.out.println(n + " is Not an Armstrong Number");

        sc.close();
	}

}

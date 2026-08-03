package Test;

import java.util.Scanner;

public class StrongNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter a Number : ");
        int n = sc.nextInt();

        int temp = n;
        int sum = 0;

        while (temp > 0) {

            int digit = temp % 10;
            int fact = 1;

            for (int i = 1; i <= digit; i++) {

                fact = fact * i;

            }

            sum = sum + fact;
            temp = temp / 10;

        }

        if (sum == n)
            System.out.println(n + " is a Strong Number");
        else
            System.out.println(n + " is Not a Strong Number");

        sc.close();
	}

}

package Test;

import java.util.Scanner;

public class DuckNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter a Number : ");
        int n = sc.nextInt();

        int temp = n;
        boolean isDuck = false;

        while (temp > 0) {

            int digit = temp % 10;

            if (digit == 0) {

                isDuck = true;
                break;

            }

            temp = temp / 10;

        }

        if (isDuck)
            System.out.println(n + " is a Duck Number");
        else
            System.out.println(n + " is Not a Duck Number");

        sc.close();
	}

}

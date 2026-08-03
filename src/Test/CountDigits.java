package Test;

import java.util.Scanner;

public class CountDigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter a Number : ");
        int n = sc.nextInt();

        int count = 0;

        while (n > 0) {

            count++;
            n = n / 10;

        }

        System.out.println("Total Digits : " + count);

        sc.close();
	}

}

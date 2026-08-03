package Test;

import java.util.Scanner;

public class AutomorphicNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter a Number : ");
        int n = sc.nextInt();

        int square = n * n;
        int temp = n;

        while (temp > 0) {

            if ((temp % 10) != (square % 10)) {

                System.out.println(n + " is Not an Automorphic Number");
                sc.close();
                return;

            }

            temp = temp / 10;
            square = square / 10;

        }

        System.out.println(n + " is an Automorphic Number");

        sc.close();
	}

}

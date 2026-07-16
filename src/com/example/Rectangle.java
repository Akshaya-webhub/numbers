package com.example;

import java.util.Scanner;

public class Rectangle {

    int length;
    int breadth;

    Rectangle(int length, int breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    int calculateArea() {
        return length * breadth;
    }

    int calculatePerimeter() {
        return 2 * (length + breadth);
    }

    void displayRectangleDetails() {
        System.out.println("\nRectangle Details");
        System.out.println("Length : " + length);
        System.out.println("Breadth : " + breadth);
        System.out.println("Area : " + calculateArea());
        System.out.println("Perimeter : " + calculatePerimeter());
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Length : ");
        int length = sc.nextInt();

        System.out.print("Enter Breadth : ");
        int breadth = sc.nextInt();

        Rectangle rectangle = new Rectangle(length, breadth);

        rectangle.displayRectangleDetails();

        sc.close();
    }
}
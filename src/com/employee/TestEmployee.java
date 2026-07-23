package com.employee;

public class TestEmployee {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee emp = new Employee(201, "Akshaya", "Developer", 50000.0, 5);

        // Before Promotion
        System.out.println("Before Promotion:");
        System.out.println("Employee ID: " + emp.getempId());
        System.out.println("Name: " + emp.getname());
        System.out.println("Designation: " + emp.getdestination());
        System.out.println("Salary: $" + emp.getsalary());
        System.out.println("Performance Rating: " + emp.getperformanceRating());

        // Promote Employee
        emp.promoteEmployee();

        // After Promotion
        System.out.println("\nAfter Promotion:");
        System.out.println("New Designation: " + emp.getdestination());
        System.out.println("Updated Salary: $" + emp.getsalary());
    }
}
	
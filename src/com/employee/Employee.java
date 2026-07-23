package com.employee;

public class Employee {
	//Attributes
	private int empId;
	private String name;
	private String destination;
	private double salary;
	private int performanceRating;
	
	//parameterized constructor
	public Employee(int empId,String name,String destination,double salary,int performanceRating) {
		this.empId=empId;
		this.name=name;
		this.destination=destination;
		this.salary=salary;
		this.performanceRating=performanceRating;
	}
	//getting methods
	public int getempId() {
		return empId;
	}
	public String getname() {
		return name;
	}
	public String getdestination() {
		return destination;
	}
	public double getsalary() {
		return salary;
	}
	public int getperformanceRating() {
		return performanceRating;
	}
	
	//setter methods
	public void setdestination(String destination) {
		this.destination=destination;
	}
	public void setsalary(double salary) {
		this.salary=salary;
	}
	//business logic method
	
	public void promoteEmployee() {

        if (performanceRating >= 4) {

            salary = salary + (salary * 0.20);

            if (destination.equalsIgnoreCase("Junior Developer")) {
            	
                destination = "Developer";
                
            } 
            else if (destination.equalsIgnoreCase("Developer")) {
                
            	destination = "Senior Developer";
            }
            else if (destination.equalsIgnoreCase("Senior Developer")) {
                
            	destination = "Team Lead";
            }

            System.out.println("Employee Promoted Successfully!");

        } else {

            System.out.println("No Promotion. Performance Rating is Low.");

        }
    }
}

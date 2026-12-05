package com.sample.UI;

import java.util.Scanner;
import com.sample.DAL.DBOperations;
import com.sample.models.Employee;

public class EmployeeCRUD {

	public static Scanner scanner= new Scanner(System.in);
	
	
	//insert Employee
	public static void insertEmployee() {
		
		System.out.print("Enter name : ");
		String name= scanner.next();
		
		System.out.print("Enter age : ");
		int age= scanner.nextInt();
		
		System.out.print("Enter city : ");
		String city= scanner.next();
		
		System.out.print("Enter designation : ");
		String dsg= scanner.next();
		
		System.out.print("Enter salary : ");
		double salary= scanner.nextDouble();
		
		Employee emp = new Employee(0,name,age,city,dsg,salary);
		
		DBOperations.insert(emp);
	}
	
	
	//update employee
	public static void updateEmployee() {
		
		System.out.print("Enter id : ");
		int id= scanner.nextInt();
		
		System.out.print("Enter name : ");
		String name= scanner.next();
		
		System.out.print("Enter age : ");
		int age= scanner.nextInt();
		
		System.out.print("Enter city : ");
		String city= scanner.next();
		
		System.out.print("Enter designation : ");
		String dsg= scanner.next();
		
		System.out.print("Enter salary : ");
		double salary= scanner.nextDouble();
		
		Employee emp = new Employee(id,name,age,city,dsg,salary);
		DBOperations.update(emp);
	}
	
	
	//to delete Employee
	public static void deleteEmployee() {
		System.out.print("Enter the ID to delete: ");
		int id= scanner.nextInt();
		
		DBOperations.delete(id);
	}
	
	public static void main(String args[]) {
		boolean retry=true;
		while(retry) {
			System.out.println("1.Insert\n2.Update\n3.Delete\n4.Print All\n0.Exit");
			int n= scanner.nextInt();
			switch(n) {
				case 1:
					insertEmployee();	
					break;
				case 2:
					updateEmployee();
					break;
				case 3:
					deleteEmployee();
					break;
				case 4: 
					DBOperations.getAllEmployees();
					break;
				case 0:
					retry = false;
					break;
				default:
					System.out.println("WrongInput");
					break;
			}
		}
		scanner.close();
	}
	
}

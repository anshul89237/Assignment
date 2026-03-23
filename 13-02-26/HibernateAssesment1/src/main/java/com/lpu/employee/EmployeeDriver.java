package com.lpu.employee;

import java.util.Scanner;


public class EmployeeDriver {
	
	public static void main(String args[])
	{
		EmployeeCRUD ec = new EmployeeCrudImp();
		Scanner input = new Scanner(System.in);
		
		while(true)
		{
		    System.out.println("\n===== EMPLOYEE MENU =====");
		    System.out.println("1. Save Employee");
		    System.out.println("2. Update Name");
		    System.out.println("3. Update Phone");
		    System.out.println("4. Delete Employee");
		    System.out.println("5. Find Employee");
		    System.out.println("6. Find All Employee");
		    System.out.println("7. Exit");
		    System.out.print("Enter choice: ");

		    int choice = input.nextInt();

		    switch(choice)
		    {
		        case 1:
		        {
		            Employee e = new Employee();

		            System.out.print("Enter ID: ");
		            e.setId(input.nextInt());
		            input.nextLine();

		            System.out.print("Enter Name: ");
		            e.setName(input.nextLine());

		            System.out.print("Enter Salary: ");
		            e.setSal(input.nextDouble());

		            System.out.print("Enter Phone: ");
		            e.setPhone(input.nextLong());

		            ec.saveEmployee(e);
		            break;
		        }

		        case 2:
		        {
		            System.out.print("Enter ID: ");
		            int id = input.nextInt();
		            input.nextLine();

		            System.out.print("Enter new Name: ");
		            String name = input.nextLine();

		            ec.updateEmployeeName(id, name);
		            break;
		        }

		        case 3:
		        {
		            System.out.print("Enter ID: ");
		            int id = input.nextInt();

		            System.out.print("Enter new Phone: ");
		            long phone = input.nextLong();

		            ec.updateEmployeePhone(id, phone);
		            break;
		        }

		        case 4:
		        {
		            System.out.print("Enter ID: ");
		            int id = input.nextInt();

		            ec.deleteEmployee(id);
		            break;
		        }

		        case 5:
		        {
		            System.out.print("Enter ID: ");
		            int id = input.nextInt();

		            ec.findEmployee(id);
		            break;
		        }

		        case 6:
		        {
		            ec.findAllEmployee();
		            break;
		        }

		        case 7:
		        {
		            System.out.println("Exiting...");
		            System.exit(0);
		        }

		        default:
		            System.out.println("Invalid Choice");
		    }
		}
	}
}

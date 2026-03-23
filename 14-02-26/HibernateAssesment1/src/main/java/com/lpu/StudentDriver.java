package com.lpu;

import java.util.Scanner;

public class StudentDriver {

	public static void main(String[] args) {
		
		StudentCRUD sc = new StudentCrudImp(); // UPCASTING
		Scanner input = new Scanner(System.in);
		
		while(true)
		{
            System.out.println("\n===== STUDENT MENU =====");
            System.out.println("1. Save Student");
            System.out.println("2. Update Name");
            System.out.println("3. Update Phone");
            System.out.println("4. Delete Student");
            System.out.println("5. Find Student");
            System.out.println("6. Find All Student");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");
            
            int choice = input.nextInt();
            
            switch(choice)
            {
            	case 1:
            	{
            		Student s = new Student();
            		s.setId(input.nextInt());
            		input.nextLine();
            		
            		s.setName(input.nextLine());
            		s.setPhone(input.nextLong());
            		sc.saveStudent(s);
            		
            		break;
            	}
            	
            	case 2:
            	{
            		int id = input.nextInt();
            		input.nextLine();
            		String name = input.nextLine();
            		sc.updateStudentName(id, name);
            		
            		break;
            	}
            	
            	case 3:
            	{
            		int id = input.nextInt();
            		long phone = input.nextLong();
            		sc.updateStudentPhone(id, phone);
            		
            		break;
            	}
            	
            	case 4:
            	{
            		int id = input.nextInt();
            		sc.deleteStudent(id);
            		break;
            	}
            	
            	case 5:
            	{
            		int id = input.nextInt();
            		sc.findStudent(id);
            		break;
            	}
            	
            	case 6:
            	{
            		sc.findAllStudent();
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

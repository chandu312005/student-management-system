package com.student;
 import java.util.Scanner;
public class Main {
	private static Scanner sc;

	public static void main(String[] args) {
		System.out.println("Project Started");

        StudentDataAddingOperation  dao = new StudentDataAddingOperation();
        sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter Name: ");
                    String name = sc.next();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();

                    System.out.print("Enter Course: ");
                    String course = sc.next();

                    System.out.print("Enter Email: ");
                    String email = sc.next();

                    System.out.print("Enter Phone: ");
                    String phone_number = sc.next();

                    Student s1 = new Student(id, name, age, course, email, phone_number);
                    dao.addStudents(s1);
                    break;

                case 2:
                    dao.getAllStudents();
                    break;

                case 3:
                    System.out.print("Enter ID to update: ");
                    int uid = sc.nextInt();

                    System.out.print("Enter Name: ");
                    String uname = sc.next();

                    System.out.print("Enter Age: ");
                    int uage = sc.nextInt();

                    System.out.print("Enter Course: ");
                    String ucourse = sc.next();

                    System.out.print("Enter Email: ");
                    String uemail = sc.next();

                    System.out.print("Enter Phone: ");
                    String uphone = sc.next();

                    Student s2 = new Student(uid, uname, uage, ucourse, uemail, uphone);
                    dao.updateStudent(s2);
                    break;

                case 4:
                    System.out.print("Enter ID to delete: ");
                    int did = sc.nextInt();

                    dao.deleteStudent(did);
                    break;

                case 5:
                    System.out.println("Exiting...");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
	}

}

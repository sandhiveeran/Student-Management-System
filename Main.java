import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        while (true) {

            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Marks");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {

                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Department: ");
                String dept = sc.nextLine();

                System.out.print("Enter Marks: ");
                int marks = sc.nextInt();

                Student s = new Student(name, dept, marks);
                dao.addStudent(s);

            }

            else if (choice == 2) {

                dao.viewStudents();

            }

            else if (choice == 3) {

                System.out.print("Enter Student ID: ");
                int id = sc.nextInt();

                System.out.print("Enter New Marks: ");
                int marks = sc.nextInt();

                dao.updateMarks(id, marks);

            }

            else if (choice == 4) {

                System.out.print("Enter Student ID to Delete: ");
                int id = sc.nextInt();

                dao.deleteStudent(id);

            }

            else if (choice == 5) {

                System.out.println("Exiting...");
                break;

            }

            else {
                System.out.println("Invalid Choice");
            }
        }

        sc.close();
    }
}
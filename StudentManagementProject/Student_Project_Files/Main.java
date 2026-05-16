import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentManagementSystem system = new StudentManagementSystem();
        
        while (true) {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. Add Subject to Student");
            System.out.println("3. Display Student Info");
            System.out.println("4. Display All Students");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");
            
            int choice = scanner.nextInt();

            if (choice == 1) {
                System.out.print("Enter ID: ");
                int id = scanner.nextInt();
                scanner.nextLine();
                System.out.print("Enter Name: ");
                String name = scanner.nextLine();
                System.out.print("Enter Major: ");
                String major = scanner.nextLine();
                system.addStudent(new Student(id, name, major));
                System.out.println("Student added successfully.");
            } 
            else if (choice == 2) {
                System.out.print("Enter Student ID: ");
                int id = scanner.nextInt();
                Student s = system.findStudent(id);
                if (s != null) {
                    scanner.nextLine();
                    System.out.print("Subject Name: ");
                    String subName = scanner.nextLine();
                    System.out.print("Credit Hours: ");
                    int hours = scanner.nextInt();
                    System.out.print("Grade (0-100): ");
                    double grade = scanner.nextDouble();
                    
                    if (grade >= 0 && grade <= 100) {
                        s.addSubject(new Subject(subName, hours, grade));
                        System.out.println("Subject added.");
                    } else {
                        System.out.println("Error: Grade must be between 0 and 100.");
                    }
                } else {
                    System.out.println("Student not found.");
                }
            } 
            else if (choice == 3) {
                System.out.print("Enter ID: ");
                int id = scanner.nextInt();
                Student s = system.findStudent(id);
                if (s != null) s.displayStudentInfo();
                else System.out.println("Student not found.");
            } 
            else if (choice == 4) {
                system.displayAll();
            } 
            else if (choice == 5) {
                System.out.println("Closing system...");
                break;
            }
        }
        scanner.close();
    }
}

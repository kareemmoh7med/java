import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        StudentManagementSystem system = new StudentManagementSystem();
        
        while (true) {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Student\n2. Add Subject to Student\n3. Display Student Info\n4. Calculate GPA\n5. Display All Students\n6. Exit");
            System.out.print("Enter choice: ");
            int choice = input.nextInt();

            if (choice == 1) { // إضافة طالب 
                System.out.print("Enter ID: "); int id = input.nextInt();
                input.nextLine(); // clear buffer
                System.out.print("Enter Name: "); String name = input.nextLine();
                if(name.isEmpty()) { System.out.println("Error: Name cannot be empty"); continue; }
                System.out.print("Enter Major: "); String major = input.nextLine();
                system.addStudent(new Student(id, name, major));
            } 
            else if (choice == 2) { // إضافة مادة 
                System.out.print("Enter Student ID: "); int id = input.nextInt();
                Student s = system.findStudent(id);
                if (s != null) {
                    input.nextLine();
                    System.out.print("Subject Name: "); String subName = input.nextLine();
                    System.out.print("Credit Hours: "); int hours = input.nextInt();
                    System.out.print("Grade: "); double grade = input.nextDouble();
                    // التحقق من الدرجة [cite: 193, 196]
                    if (grade < 0 || grade > 100) {
                        System.out.println("Invalid grade. Must be 0-100."); 
                    } else {
                        s.addSubject(new Subject(subName, hours, grade));
                        System.out.println("Subject added!"); 
                    }
                } else { System.out.println("Error: Student not found."); }
            }
            else if (choice == 3) { // عرض بيانات طالب
                System.out.print("Enter Student ID: "); int id = input.nextInt();
                Student s = system.findStudent(id);
                if (s != null) s.displayStudentInfo();
                else System.out.println("Not found.");
            }
            else if (choice == 4) { // حساب GPA
                System.out.print("Enter Student ID: "); int id = input.nextInt();
                Student s = system.findStudent(id);
                if (s != null) System.out.println("GPA: " + s.calculateGPA());
                else System.out.println("Not found.");
            }
            else if (choice == 5) { // عرض الكل
                system.displayAllStudents();
            }
            else if (choice == 6) { // خروج
                System.out.println("Exiting...");
                break;
            }
        }
    }
}
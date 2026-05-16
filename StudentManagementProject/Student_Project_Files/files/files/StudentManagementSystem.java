import java.util.ArrayList;
import java.util.Scanner;

// ===============================
// StudentManagementSystem Class
// ده الكلاس اللي بيدير كل العمليات في السيستم
// ===============================
public class StudentManagementSystem {

    // قايمة بكل الطلاب في السيستم
    ArrayList<Student> students = new ArrayList<>();

    // Scanner عشان نقرأ من المستخدم
    Scanner input = new Scanner(System.in);

    // ===============================
    // Feature 1: Add Student
    // بتضيف طالب جديد للسيستم
    // ===============================
    public void addStudent(Student s) {
        students.add(s);
    }

    // ===============================
    // Search Student (Helper Method)
    // بتدور على طالب بالـ ID - بتتستخدم في كل العمليات
    // لو لقته بترجعه، لو ملقتوش بترجع null
    // ===============================
    public Student searchStudent(int id) {
        for (Student s : students) {
            if (s.id == id) {
                return s; // لقيناه
            }
        }
        return null; // ملقيناهوش
    }

    // ===============================
    // Feature 2: Add Subject to Student
    // بتضيف مادة لطالب معين
    // ===============================
    public void addSubjectToStudent() {
        System.out.print("Enter Student ID: ");
        int id = input.nextInt();
        input.nextLine(); // تنظيف البافر

        Student student = searchStudent(id);

        // لو الطالب مش موجود
        if (student == null) {
            System.out.println("Error: Student not found.");
            return;
        }

        System.out.print("Enter Subject Name: ");
        String subjectName = input.nextLine();

        System.out.print("Enter Credit Hours: ");
        int creditHours = input.nextInt();

        System.out.print("Enter Grade: ");
        double grade = input.nextDouble();
        input.nextLine(); // تنظيف البافر

        // Validation: الدرجة لازم تكون بين 0 و 100
        if (grade < 0 || grade > 100) {
            System.out.println("Invalid grade. Please enter a value between 0 and 100.");
            return;
        }

        // بنعمل المادة ونضيفها للطالب
        Subject subject = new Subject(subjectName, creditHours, grade);
        student.addSubject(subject);
    }

    // ===============================
    // Feature 3: Display Student Info
    // بتعرض بيانات طالب معين بالـ ID
    // ===============================
    public void displayStudentInfo() {
        System.out.print("Enter Student ID: ");
        int id = input.nextInt();
        input.nextLine(); // تنظيف البافر

        Student student = searchStudent(id);

        if (student == null) {
            System.out.println("Error: Student not found.");
            return;
        }

        // بنستدعي الميثود من كلاس Student
        student.displayStudentInfo();
    }

    // ===============================
    // Feature 4: Calculate GPA
    // بتحسب وتعرض الـ GPA لطالب معين
    // ===============================
    public void calculateStudentGPA() {
        System.out.print("Enter Student ID: ");
        int id = input.nextInt();
        input.nextLine(); // تنظيف البافر

        Student student = searchStudent(id);

        if (student == null) {
            System.out.println("Error: Student not found.");
            return;
        }

        // بنحسب الـ GPA ونعرضه
        double gpa = student.calculateGPA();
        System.out.println("Student: " + student.name);
        System.out.println("GPA: " + gpa);
    }

    // ===============================
    // Feature 5: Display All Students
    // بتعرض كل الطلاب في السيستم
    // ===============================
    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        System.out.println("Students in the system:");
        // بنعرض كل طالب برقمه التسلسلي واسمه وـ ID
        for (int i = 0; i < students.size(); i++) {
            Student s = students.get(i);
            System.out.println((i + 1) + ". " + s.name + " (ID: " + s.id + ")");
        }
    }

    // ===============================
    // Feature 6: Remove Student
    // بتحذف طالب من السيستم بالـ ID
    // ===============================
    public void removeStudent() {
        System.out.print("Enter Student ID to remove: ");
        int id = input.nextInt();
        input.nextLine(); // تنظيف البافر

        Student student = searchStudent(id);

        if (student != null) {
            students.remove(student);
            System.out.println("Student removed successfully.");
        } else {
            System.out.println("Error: Student not found.");
        }
    }

    // ===============================
    // Feature 7: Remove Subject
    // بتحذف مادة من عند طالب معين
    // ===============================
    public void removeSubject() {
        System.out.print("Enter Student ID: ");
        int id = input.nextInt();
        input.nextLine(); // تنظيف البافر

        Student student = searchStudent(id);

        if (student == null) {
            System.out.println("Error: Student not found.");
            return;
        }

        if (student.subjects.isEmpty()) {
            System.out.println("This student has no subjects.");
            return;
        }

        // بنعرض المواد عشان اليوزر يختار
        System.out.println("Select subject to remove:");
        for (int i = 0; i < student.subjects.size(); i++) {
            System.out.println((i + 1) + ". " + student.subjects.get(i).subjectName);
        }

        System.out.print("Enter choice: ");
        int choice = input.nextInt();
        input.nextLine(); // تنظيف البافر

        // Validation: الاختيار لازم يكون في النطاق الصح
        if (choice > 0 && choice <= student.subjects.size()) {
            student.subjects.remove(choice - 1);
            System.out.println("Subject removed successfully.");
        } else {
            System.out.println("Error: Invalid subject number.");
        }
    }

    // ===============================
    // Feature 8: Show Highest GPA
    // بتعرض الطالب صاحب أعلى GPA في السيستم
    // ===============================
    public void showHighestGPA() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        System.out.println("Calculating highest GPA...");

        // بنفترض إن أول طالب هو الأعلى
        Student topStudent = students.get(0);

        // بنقارن مع باقي الطلاب
        for (Student s : students) {
            if (s.calculateGPA() > topStudent.calculateGPA()) {
                topStudent = s; // لو لقينا أعلى بنحدّث
            }
        }

        System.out.println("\nStudent with Highest GPA:");
        System.out.println("Name: " + topStudent.name);
        System.out.println("ID: " + topStudent.id);
        System.out.println("GPA: " + topStudent.calculateGPA());
    }

    // ===============================
    // Feature 9: Convert Numeric to Letter Grade
    // بتحول درجة رقمية لحرف
    // ===============================
    public void convertNumericToLetter() {
        System.out.print("Enter numeric grade: ");
        double grade = input.nextDouble();
        input.nextLine(); // تنظيف البافر

        // Validation
        if (grade < 0 || grade > 100) {
            System.out.println("Invalid grade. Please enter a value between 0 and 100.");
            return;
        }

        // بنعمل Subject مؤقت عشان نستخدم ميثود getLetterGrade
        Subject tempSubject = new Subject("Temp", 0, grade);
        System.out.println("Letter grade: " + tempSubject.getLetterGrade());
    }
}

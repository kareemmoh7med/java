import java.util.Scanner;

// ===============================
// Main Class
// ده المحرك الرئيسي للبرنامج
// بيربط شغل التيم كله ببعضه
// ===============================
public class Main {

    public static void main(String[] args) {

        // بنعمل نسخة من السيستم وسكانر للمدخلات
        StudentManagementSystem system = new StudentManagementSystem();
        Scanner input = new Scanner(System.in);

        // البرنامج يفضل شغال لحد ما اليوزر يختار الخروج
        while (true) {

            // ===== طباعة القايمة =====
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Add Subject to Student");
            System.out.println("3. Display Student Information");
            System.out.println("4. Calculate Student GPA");
            System.out.println("5. Display All Students");
            System.out.println("6. Remove Student");
            System.out.println("7. Remove Subject");
            System.out.println("8. Show student with highest GPA");
            System.out.println("9. Convert numeric grade to letter grade");
            System.out.println("10. Exit");
            System.out.print("Enter your choice: ");

            // ===== قراءة الاختيار =====
            int choice = input.nextInt();
            input.nextLine(); // مهم جداً: تنظيف البافر بعد nextInt عشان الأسماء تتقرأ صح

            System.out.println(); // سطر فاضل عشان الشكل يبقى أحسن

            // ===== Switch Case: بيوزع الشغل على كل ميثود =====
            switch (choice) {

                case 1:
                    // Feature 1: إضافة طالب جديد
                    System.out.print("Enter Student ID: ");
                    int id = input.nextInt();
                    input.nextLine(); // تنظيف البافر

                    System.out.print("Enter Name: ");
                    String name = input.nextLine();

                    // Validation: الاسم ميكونش فاضي
                    if (name.trim().isEmpty()) {
                        System.out.println("Error: Name cannot be empty.");
                        break;
                    }

                    System.out.print("Enter Major: ");
                    String major = input.nextLine();

                    // بنعمل الطالب ونضيفه للسيستم
                    Student newStudent = new Student(id, name, major);
                    system.addStudent(newStudent);
                    System.out.println("Student added successfully.");
                    break;

                case 2:
                    // Feature 2: إضافة مادة لطالب (شغل كريم محمود)
                    system.addSubjectToStudent();
                    break;

                case 3:
                    // Feature 3: عرض بيانات طالب (شغل جابر وكيجو)
                    system.displayStudentInfo();
                    break;

                case 4:
                    // Feature 4: حساب الـ GPA (شغل كريم محمود)
                    system.calculateStudentGPA();
                    break;

                case 5:
                    // Feature 5: عرض كل الطلاب (شغل جابر)
                    system.displayAllStudents();
                    break;

                case 6:
                    // Feature 6: حذف طالب (شغل كريم محمد - زيادة للجروب الكبير)
                    system.removeStudent();
                    break;

                case 7:
                    // Feature 7: حذف مادة من عند طالب (شغل كريم محمد - زيادة للجروب الكبير)
                    system.removeSubject();
                    break;

                case 8:
                    // Feature 8: عرض الطالب صاحب أعلى GPA (شغل كريم محمود - زيادة)
                    system.showHighestGPA();
                    break;

                case 9:
                    // Feature 9: تحويل درجة رقمية لحرف
                    system.convertNumericToLetter();
                    break;

                case 10:
                    // الخروج من البرنامج
                    System.out.println("Goodbye! See you soon.");
                    input.close();
                    return; // بنخرج من الـ main

                default:
                    // لو اليوزر دخل رقم مش في القايمة
                    System.out.println("Invalid option. Please try again.");
                    break;
            }
        }
    }
}

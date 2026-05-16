import java.util.ArrayList;

// ===============================
// Student Class
// بتمثل الطالب في السيستم
// ===============================
public class Student {

    // ---------- Attributes ----------
    int id;        // رقم الطالب التعريفي
    String name;   // اسم الطالب
    String major;  // التخصص

    // قايمة بالمواد اللي الطالب مسجلها
    ArrayList<Subject> subjects = new ArrayList<>();

    // ---------- Constructor ----------
    // بنبني الطالب ونديله الـ id والاسم والتخصص
    public Student(int id, String name, String major) {
        this.id = id;
        this.name = name;
        this.major = major;
    }

    // ===============================
    // Add Subject Method
    // بتضيف مادة للطالب
    // ===============================
    public void addSubject(Subject subject) {
        subjects.add(subject);
        System.out.println("Subject added to " + name + " successfully.");
    }

    // ===============================
    // Calculate GPA Method
    // بتحسب الـ GPA بناءً على الدرجات والساعات
    // المعادلة: مجموع (الدرجة × الساعات) / مجموع الساعات
    // ===============================
    public double calculateGPA() {
        double totalPoints = 0; // مجموع النقاط
        int totalHours = 0;     // مجموع الساعات

        // بنلف على كل المواد
        for (Subject s : subjects) {
            totalPoints += s.grade * s.creditHours; // درجة × ساعات
            totalHours += s.creditHours;             // نجمع الساعات
        }

        // لو مفيش مواد نرجع صفر عشان منقسمش على صفر
        if (totalHours == 0) {
            return 0;
        }

        return totalPoints / totalHours; // النتيجة النهائية
    }

    // ===============================
    // Display Student Info Method
    // بتعرض كل بيانات الطالب ومواده
    // ===============================
    public void displayStudentInfo() {
        System.out.println("Student ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Major: " + major);
        System.out.println("Subjects:");

        // لو مفيش مواد
        if (subjects.isEmpty()) {
            System.out.println("  No subjects added yet.");
        } else {
            // نعرض كل مادة وبياناتها
            for (Subject s : subjects) {
                System.out.println("  " + s.subjectName
                        + " - Grade: " + s.grade
                        + " - Credit Hours: " + s.creditHours);
            }
        }
    }
}

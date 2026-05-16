import java.util.ArrayList;

public class StudentManagementSystem {
    ArrayList<Student> students = new ArrayList<>();

    // إضافة طالب جديد [cite: 55]
    public void addStudent(Student s) {
        students.add(s);
        System.out.println("Student is added successfully"); 
    }

    // البحث عن طالب بالـ ID [cite: 56]
    public Student findStudent(int id) {
        for (Student s : students) {
            if (s.id == id) return s;
        }
        return null; // لو ملقاش الطالب [cite: 140, 198]
    }

    // عرض كل الطلاب المسجلين [cite: 57]
    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students in the system.");
        } else {
            for (Student s : students) {
                System.out.println(s.id + ". " + s.name);
            }
        }
    }
}
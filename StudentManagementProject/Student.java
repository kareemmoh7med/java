import java.util.ArrayList;

public class Student {
    int id; 
    String name;
    String major; 
    ArrayList<Subject> subjects;

    public Student(int id, String name, String major) {
        this.id = id;
        this.name = name;
        this.major = major;
        this.subjects = new ArrayList<>();
    }

    // إضافة مادة للطالب [cite: 40]
    public void addSubject(Subject s) {
        subjects.add(s);
    }

    // حساب الـ GPA بناءً على الساعات المعتمدة [cite: 41, 59]
    public double calculateGPA() {
        if (subjects.isEmpty()) return 0;
        double totalPoints = 0;
        int totalHours = 0;
        for (Subject s : subjects) {
            totalPoints += (s.grade * s.creditHours); 
            totalHours += s.creditHours;
        }
        return totalPoints / totalHours; 
    }

    // عرض بيانات الطالب ومواده [cite: 42]
    public void displayStudentInfo() {
        System.out.println("ID: " + id + ", Name: " + name + ", Major: " + major);
        System.out.println("Subjects:");
        for (Subject s : subjects) {
            System.out.println("- " + s.subjectName + ": " + s.grade + " (Hours: " + s.creditHours + ")");
        }
    }
}
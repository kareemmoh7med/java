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

    public void addSubject(Subject s) {
        subjects.add(s);
    }

    public double calculateGPA() {
        if (subjects.isEmpty()) return 0.0;
        double totalPoints = 0;
        int totalHours = 0;
        for (Subject s : subjects) {
            double point;
            if (s.grade >= 90) point = 4.0;
            else if (s.grade >= 80) point = 3.0;
            else if (s.grade >= 70) point = 2.0;
            else if (s.grade >= 60) point = 1.0;
            else point = 0.0;
            
            totalPoints += (point * s.creditHours);
            totalHours += s.creditHours;
        }
        return totalHours == 0 ? 0.0 : totalPoints / totalHours;
    }

    public void displayStudentInfo() {
        System.out.println("ID: " + id + " | Name: " + name + " | Major: " + major);
        System.out.printf("GPA: %.2f\n", calculateGPA());
        if (!subjects.isEmpty()) {
            System.out.println("Subjects recorded:");
            for (Subject s : subjects) {
                System.out.println(" - " + s.subjectName + ": Grade " + s.grade + " (" + s.creditHours + " Hours)");
            }
        }
    }
}

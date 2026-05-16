public class Subject {
    String subjectName; // اسم المادة [cite: 47]
    int creditHours;    // عدد الساعات المعتمدة [cite: 48]
    double grade;       // الدرجة [cite: 49]

    // Constructor لتعريف المادة
    public Subject(String subjectName, int creditHours, double grade) {
        this.subjectName = subjectName;
        this.creditHours = creditHours;
        this.grade = grade;
    }
}
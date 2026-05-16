// ===============================
// Subject Class
// بتمثل المادة الدراسية
// ===============================
public class Subject {

    // ---------- Attributes ----------
    String subjectName; // اسم المادة
    int creditHours;    // عدد الساعات المعتمدة
    double grade;       // الدرجة اللي الطالب أخدها

    // ---------- Constructor ----------
    // بنبني المادة ونديها الاسم والساعات والدرجة
    public Subject(String name, int hours, double g) {
        subjectName = name;  // بنحفظ اسم المادة
        creditHours = hours; // بنحفظ عدد الساعات
        grade = g;           // بنحفظ الدرجة
    }

    // ===============================
    // Get Letter Grade Method
    // بتحول الدرجة الرقمية لحرف (A, B, C, D, F)
    // ===============================
    public String getLetterGrade() {
        if (grade >= 90) {
            return "A"; // ممتاز
        } else if (grade >= 80) {
            return "B"; // جيد جداً
        } else if (grade >= 70) {
            return "C"; // جيد
        } else if (grade >= 60) {
            return "D"; // مقبول
        } else {
            return "F"; // راسب
        }
    }
}

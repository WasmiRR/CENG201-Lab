package lab7.exercise1.exercise2;
/*
 * Name and Surname : Enes Atıcı
 * Student ID       : 240444030
 * Date             : 30.11.2026
 */
class Student {
    int studentId;
    String name;
    int grade;

    public Student(int studentId, String name, int grade) {
        this.studentId = studentId;
        this.name = name;
        this.grade = grade;
    }

    public String toString() {
        return studentId + " - " + name + " - " + grade;
    }
}

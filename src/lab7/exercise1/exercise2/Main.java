package lab7.exercise1.exercise2;
/*
 * Name and Surname : Enes Atıcı
 * Student ID       : 240444030
 * Date             : 30.11.2026
 */
public class Main {

    public static void main(String[] args) {

        StudentQueue waitingQueue = new StudentQueue();
        StudentDoublyList studentList = new StudentDoublyList();

        // TODO 1: Create five Student objects.
        Student s1 = new Student(24444001, "Ali", 0);
        Student s2 = new Student(24444002, "Ayse", 0);
        Student s3 = new Student(24444003, "Mehmet", 0);
        Student s4 = new Student(24444004, "Zeynep", 0);
        Student s5 = new Student(24444005, "Can", 0);

        // TODO 2: Insert all students into studentList.
        studentList.insertEnd(s1);
        studentList.insertEnd(s2);
        studentList.insertEnd(s3);
        studentList.insertEnd(s4);
        studentList.insertEnd(s5);

        // TODO 3: Enqueue all students into waitingQueue.
        waitingQueue.enqueue(s1);
        waitingQueue.enqueue(s2);
        waitingQueue.enqueue(s3);
        waitingQueue.enqueue(s4);
        waitingQueue.enqueue(s5);

        // TODO 4: Display the initial waiting queue.
        waitingQueue.display();

        // TODO 5: Grade the first three students.
        System.out.println("\n--- Grading Assignments ---");
        int[] newGrades = {80, 95, 65};
        for (int i = 0; i < 3; i++) {
            Student gradedStudent = waitingQueue.dequeue();
            if (gradedStudent != null) {
                studentList.updateGrade(gradedStudent.studentId, newGrades[i]);
                System.out.println(gradedStudent.name + " graded: " + newGrades[i]);
            }
        }

        // TODO 6: Display the remaining waiting queue.
        waitingQueue.display();

        // TODO 7: Search for student ID 24444004.
        System.out.println("\n--- Search Student ---");
        Student found = studentList.search(24444004);
        if (found != null) {
            System.out.println("Student found: " + found);
        } else {
            System.out.println("Student not found.");
        }

        // TODO 8: Delete student ID 24444005.
        System.out.println("\n--- Delete Student ---");
        if (studentList.delete(24444005)) {
            System.out.println("Student 24444005 deleted successfully.");
        }

        // TODO 9: Display all student records.
        studentList.displayForward();

        // TODO 10: Choose one of the sorting algorithms and display the record.
        System.out.println("\n--- Selection Sort Result ---");
        studentList.selectionSort();
        studentList.displayForward();
    }
}

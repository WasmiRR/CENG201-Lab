package lab7.exercise1.exercise2;
/*
 * Name and Surname : Enes Atıcı
 * Student ID       : 240444030
 * Date             : 30.11.2026
 */

public class StudentQueue {

    class Node {
        Student data;
        Node next;

        Node(Student data) {
            this.data = data;
        }
    }

    Node front;
    Node rear;

    // TODO 1: Check whether the queue is empty.
    public boolean isEmpty() {
        return front == null;
    }

    // TODO 2: Add a student to the rear of the queue.
    public void enqueue(Student s) {
        Node newNode = new Node(s);
        if (isEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
    }

    // TODO 3: Remove and return the student at the front.
    public Student dequeue() {
        if (isEmpty()) {
            return null;
        }
        Student removed = front.data;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        return removed;
    }

    public void display() {
        Node current = front;

        System.out.println("\nWaiting Queue:");

        if (isEmpty()) {
            System.out.println("No students are waiting.");
            return;
        }

        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}
package project;

public class CourseList {
    private Node<Course> head; //Zincirin başını oluşturuyoruz.

    public CourseList(){
        this.head = null;
    }

    //listenin sonuna yeni ders eklemek için;
    public void addCourse(Course course){
        Node<Course> newNode = new Node<>(course); //course alıp listeye eklemeye yarıyor bu satır da.
        if (head==null){
            head = newNode;
            return;
        }

        Node<Course> current = head;
        while (current.next != null){
            current = current.next;
        }
        current.next = newNode;
    }
    // Ders koduna göre ders arar büyük küçük harf fark etmez
    public Course findCourseByCode(String courseCode) {
        Node<Course> current = head;

        while (current != null) {
            if (current.data.getCourseCode().equalsIgnoreCase(courseCode)) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }

    // Ders koduna göre dersi listeden siler eğer silindiyse true döndürür
    public boolean removeCourseByCode(String courseCode) {
        if (head == null) { //Baştakini boşsa silecek bir şey yok zaten
            return false;
        }

        // Silinecek ders ilk sıradaysa baş düğümü bir yana kaydır gene büyük küçük harfi görmezden gel
        if (head.data.getCourseCode().equalsIgnoreCase(courseCode)) {
            head = head.next;
            return true;
        }

        Node<Course> prev = head;  //silenecek düğümün bir arkasındakini tutuyor
        Node<Course> current = head.next; //silinecek düğümden bir sonrakini tutuyoruz

        while (current != null) { //sırayla geziyor
            if (current.data.getCourseCode().equalsIgnoreCase(courseCode)) { //eğer aradığımızı bulursak
                prev.next = current.next; //önceki düğümün ilerisini şu anki silinen düğümün önüdekine bağlıyor
                return true;
            }
            prev = current; //arkadaki şimdiki oluyo
            current = current.next; //şimdikinin önündeki şimdiki düğüm oluyor
        }
        return false;
    }

    // Listedeki tüm dersleri ekrana basar
    public void showCourses() {
        if (head == null) { //başı boşsa düğüm yoktur
            System.out.println("Listede kayıtlı ders bulunmuyor.");
            return;
        }

        Node<Course> current = head;
        while (current != null) {
            System.out.println(" - " + current.data); //current.data içeriğini yani o anki dersi ekrana yazıyo
            current = current.next;
        }
    }

    public Node<Course> getHead() {
        return head;
    }
}



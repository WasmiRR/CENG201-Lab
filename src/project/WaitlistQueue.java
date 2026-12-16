package project;

public class WaitlistQueue {
    private Node<String> front; //Sıranın en önündeki kişi
    private Node<String> rear; // Sıranın en arkasındaki kişi


    public WaitlistQueue() {
        this.front = null;
        this.rear = null;
    }


    public void enqueue(String Student) {

        Node<String> newNode = new Node<>(Student); //sıraya yeni birini eklerken kulalnırız
        if (rear == null) { //en arka boşsa demek ki ilk eleman ikisi de olacak
            front = newNode;
            rear = newNode;
            return;
        }
        rear.next = newNode; //arkasındaki boşluğa kaydırıyoruz en arkadaki kaybolmasın
        rear = newNode; // artık en arka yeni düğüm oluyor
    }

    public String dequeue() { //voidde return yazamazsın, çıkan öğrenciyi döndürmek için string.
        // burada String Student demeye gerek yok çünkü eklerken kimi eklediğini söylemek zorundasın ama çıkarırken direkt çıkarabilirsin.
        if (front == null) {
            return null; //sıra boşsa zaten boş çevir.
        }
        String removedStudent = front.data; //sıradan çıkan kişinin bilgisini geçici olarak tut
        front = front.next; //sonra kaydır

        if (front == null) {
            rear = null; //eğer en arka boşsa rear eski düğümü göstereceği için kuyruk tamamen boşaldığında rearı da null yap.
        }
        return removedStudent;  //çıkan öğrencinin bilgisini göster.

    }

    public boolean isEmpty() { //Dolu mu boş mu kontrolü sıra için
        if (front == null) {
            return true;
        } else {
            return false;
        }
    }
        public void displayQueue () {           //Sırayı göstermek için
            if (front == null) { //eğer öndeki boşsa sıra da boştur.
                System.out.println("Queue is empty..");
                return;
            }
            Node<String> current = front; //hepsini gezmek için öne bir tane veri veriyoruz
            while (current != null) { //boş olana kadar gez
                System.out.println(current.data); // bu sırada datalarını söyle
                current = current.next; // sonra bir sonrakine kaydır
            }
        }

}









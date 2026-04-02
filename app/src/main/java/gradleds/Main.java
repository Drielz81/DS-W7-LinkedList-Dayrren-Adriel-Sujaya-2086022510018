package gradleds;
import gradleds.*;

public class Main {
    public static void main(String[] args) {
        LinkedList LL = new LinkedList();

        LL.tambahDepan(20);
        LL.tambahDepan(10);
        LL.display();

        LL.tambahBelakang(30);
        LL.tambahBelakang(40);
        LL.display();

        boolean ketemu1 = LL.search(30);
        if (ketemu1){
            System.out.println("true");
        } else{
            System.out.println("false");
        }
        LL.delete(20);
        LL.display();
        LL.delete(10);
        LL.display();
        boolean ketemu2 = LL.search(100);
        if (ketemu2){
            System.out.println("true");
        } else {
            System.out.println("false");
        }
    }
}

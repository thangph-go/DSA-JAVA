package btTH00.bt02;
import java.util.Scanner;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
    }
}

class LinkedList {
    Node first;


    void addLast(int x) {
        Node newNode = new Node(x);

        if(first == null) {
            first = newNode;
            return;
        }

        Node p = first;
        while(p.next != null) {
            p = p.next;
        }

        p.next = newNode;
    }

    void removeDuplicate() {
        Node p = first;

        while(p.next != null) {
            Node q = p;
            while(q.next != null) {
                if(q.next.data == p.data) {
                    q.next = q.next.next;
                } else {
                    q = q.next;
                }
            }
            p = p.next;
        }
    }

    void display() {
        Node p = first;
        while(p != null) {
            System.out.print(p.data + " ");
            p = p.next;
        }
    }


}
public class SIngleLinkedList {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int  n = scanner.nextInt();
        LinkedList list = new LinkedList();

        for (int i = 0; i < n; i++) {
            list.addLast(scanner.nextInt());
        }

        list.removeDuplicate();
        list.display();
    }
}

package codeptit.ctdl_006;

import java.util.Scanner;

class NewNode {
    int data;
    NewNode next;

    NewNode(int data) {
        this.data = data;
    }
}

class MyLinkedList {
    NewNode first;

    void addLast(int x) {
        NewNode node = new NewNode(x);
        if (first == null) {
            first = node;
            return;
        }

        NewNode p = first;

        while(p.next != null) {
            p = p.next;
        }

        p.next = node;
    }

    void removeDuplicate() {
        NewNode  p = first;

        while(p != null) {
            NewNode q = p;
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
        NewNode p = first;

        while(p != null) {
            System.out.print(p.data + " ");
            p = p.next;
        }
    }
}

public class CTDL_006 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        MyLinkedList list = new MyLinkedList();
        for (int i = 0; i < n; i++) {
            list.addLast(scanner.nextInt());
        }

        list.removeDuplicate();
        list.display();
    }
}

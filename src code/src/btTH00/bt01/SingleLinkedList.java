package btTH00.bt01;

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

    int removeAll(int x) {
        int count = 0;

        while(first != null && first.data == x) {
            first = first.next;
            count++;
        }

        Node p = first;
        while(p.next != null & p.next != null) {
            if(p.next.data == x) {
                p.next = p.next.next;
                count++;
            } else {
                p = p.next;
            }
        }

        return count;
    }

    void display() {
        Node p = first;

        while(p != null) {
            System.out.print(p.data + " ");
            p = p.next;
        }
    }
}

public class SingleLinkedList {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int  n = scanner.nextInt();
        LinkedList list = new LinkedList();

        for (int i = 0; i < n; i++) {
            list.addLast(scanner.nextInt());
        }

        int x = scanner.nextInt();
        list.removeAll(x);
        list.display();
    }
}

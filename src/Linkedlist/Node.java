package Linkedlist;

public class Node {
    int data;

    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
}

class LinkedList1 {
    public static void printLinkedList(Node head) {
        Node curr = head;
        while (curr != null) {
            System.out.print(curr.data + " ");
            curr = curr.next;
        }
    }

    public static void printLinkedListRecursive(Node head) {
        if (head == null) return;
        System.out.print(head.data + " ");
        printLinkedListRecursive(head.next);
    }

    static Node insertAtStart(int val, Node head) {
        Node node = new Node(val);
        node.next = head;
        return node;
    }

    static Node insertAtLast(Node head, int x) {
        Node temp = new Node(x);
        if (head == null) return temp;
        Node curr = head;
        while (curr.next != null) {
            curr = curr.next;
        }

        curr.next = temp;

        return head;
    }

    public static void main(String[] args) {
        Node head = new Node(10);
        Node temp1 = new Node(20);
        Node temp2 = new Node(40);
        Node temp3 = new Node(50);

        head.next = temp1;
        temp1.next = temp2;
        temp2.next = temp3;

        printLinkedList(head);
        System.out.println();
        head = insertAtStart(5, head);
        head = insertAtStart(15, head);
        head = insertAtStart(85, head);
        printLinkedListRecursive(head);
        System.out.println();
        head = insertAtLast(head, 87);
        printLinkedList(head);
    }
}

//Iterative solution is better than the recursive call, as it takes n auxiliary space in call stack for storage of functions as many times it is called along with O(n) time
//complexity, which is not the case with iterative solution
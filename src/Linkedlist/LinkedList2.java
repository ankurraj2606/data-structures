package Linkedlist;

public class LinkedList2 {
    static Node insertAtPosition(int pos, int val, Node head) {
        Node temp = new Node(val);
        Node curr = head;
        if (pos == 1) {
            temp.next = head;
            return temp;
        }
        int posCurr = 1;
        while (posCurr != pos - 1) {
            posCurr++;
            curr = curr.next;
            if (curr == null) return head;
        }
        temp.next = curr.next;
        curr.next = temp;

        return head;
    }

    public static void main(String[] args) {
        Node head = new Node(5);
        insertAtPosition(2, 20, head);
        insertAtPosition(2, 45, head);
        insertAtPosition(3, 65, head);
        insertAtPosition(5, 65, head);
        LinkedList1.printLinkedList(head);
    }
}

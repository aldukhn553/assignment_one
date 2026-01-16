package singly;

public class Q6_RotateRight {
    public static Node rotate(Node head, int k) {
        if (head == null || k == 0) return head;

        Node curr = head;
        int count = 1;
        while (curr.next != null) {
            curr = curr.next;
            count++;
        }

        curr.next = head; // جعل القائمة دائرية مؤقتًا
        k = k % count;

        for (int i = 0; i < count - k; i++)
            curr = curr.next;

        head = curr.next;
        curr.next = null;
        return head;
    }
}


/*
 * Q6: Rotate Linked List to the right by k places
 */


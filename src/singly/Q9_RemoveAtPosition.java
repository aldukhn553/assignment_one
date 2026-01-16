package singly;

   public class Q9_RemoveAtPosition {
    public static Node removeAt(Node head, int pos) {
        if (pos == 0) return head.next;
        Node curr = head;
        for (int i = 0; i < pos - 1; i++)
            curr = curr.next;
        curr.next = curr.next.next;
        return head;
    }
}


/*
 * Q9: Remove node at specific position
 */




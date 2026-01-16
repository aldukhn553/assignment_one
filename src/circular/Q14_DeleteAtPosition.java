package circular;

public class Q14_DeleteAtPosition {


/*
 * Q14: Delete node at specific position in circular linked list
 */


    public static CNode deleteAt(CNode head, int pos) {
        if (head == null) return null;

        if (pos == 0) {
            CNode temp = head;
            while (temp.next != head)
                temp = temp.next;
            if (temp == head) return null; // عقدة واحدة فقط
            temp.next = head.next;
            return head.next;
        }

        CNode curr = head;
        for (int i = 0; i < pos - 1; i++)
            curr = curr.next;
        curr.next = curr.next.next;
        return head;
    }
}

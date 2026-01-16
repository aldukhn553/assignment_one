package circular;

public class Q16_SplitList {


/*
 * Q16: Split circular linked list into two halves
 */


    public static CNode[] split(CNode head) {
        if (head == null) return new CNode[]{null, null};

        CNode slow = head, fast = head;

        while (fast.next != head && fast.next.next != head) {
            slow = slow.next;
            fast = fast.next.next;
        }

        CNode head1 = head;
        CNode head2 = slow.next;

        slow.next = head1; // إغلاق النصف الأول
        if (fast.next.next == head) fast = fast.next;
        fast.next = head2; // إغلاق النصف الثاني

        return new CNode[]{head1, head2};
    }
}

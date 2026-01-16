package doubly;

public class Q10_RemoveDuplicates {


/*
 * Q10: Remove duplicate elements from doubly linked list
 */


    public static void removeDuplicates(DNode head) {
        for (DNode i = head; i != null; i = i.next) {
            for (DNode j = i.next; j != null; j = j.next) {
                if (i.data == j.data) {
                    j.prev.next = j.next;
                    if (j.next != null)
                        j.next.prev = j.prev;
                }
            }
        }
    }
}

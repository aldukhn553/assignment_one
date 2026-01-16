package circular;

public class Q15_Search {
    public static boolean search(CNode head, int key) {
        if (head == null) return false;

        CNode temp = head;
        do {
            if (temp.data == key)
                return true;
            temp = temp.next;
        } while (temp != head);

        return false;
    }
}


/*
 * Q15: Search element in circular linked list
 */


package doubly;

public class Q12_Search {


/*
 * Q12: Search element in doubly linked list
 */


    public static boolean search(DNode head, int key) {
        while (head != null) {
            if (head.data == key)
                return true;
            head = head.next;
        }
        return false;
    }
}

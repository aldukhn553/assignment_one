package doubly;

public class Q11_ReverseTraversal {


/*
 * Q11: Traverse doubly linked list in reverse order
 */


    public static void printReverse(DNode head) {
        DNode temp = head;
        // الوصول للنهاية
        while (temp.next != null)
            temp = temp.next;

        // الطباعة بالعكس
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.prev;
        }
    }
}

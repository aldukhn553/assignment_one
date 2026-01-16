package circular;



/*
 * Q13: Insert node at specific position in circular linked list
 */
public class Q13_InsertAtPosition {

    public static CNode insertAt(CNode head, int data, int pos) {
        CNode newNode = new CNode(data);

        if (pos == 0) {
            if (head == null) {
                newNode.next = newNode;
                return newNode;
            }
            CNode temp = head;
            while (temp.next != head)
                temp = temp.next;
            temp.next = newNode;
            newNode.next = head;
            return newNode;
        }

        CNode curr = head;
        for (int i = 0; i < pos - 1; i++)
            curr = curr.next;
        newNode.next = curr.next;
        curr.next = newNode;
        return head;
    }
}

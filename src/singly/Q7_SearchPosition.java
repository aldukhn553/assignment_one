package singly;

class Q7_SearchPosition {
    public static int search(Node head, int key) {
        int index = 0;
        while (head != null) {
            if (head.data == key) return index;
            head = head.next;
            index++;
        }
        return -1;
    }
}


/*
 * Q7: Search for element in singly linked list
 */


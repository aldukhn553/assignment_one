package doubly;

public class DNode {


/*
 * تعريف DNode للقائمة المزدوجة
 */

    int data;
    DNode prev, next;

    public DNode(int data) {
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}

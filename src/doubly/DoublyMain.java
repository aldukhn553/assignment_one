package doubly;

public class DoublyMain {


    public static void main(String[] args) {
        // إنشاء القائمة المزدوجة: 1 <-> 2 <-> 2 <-> 3
        DNode head = new DNode(1);
        head.next = new DNode(2);
        head.next.prev = head;
        head.next.next = new DNode(2);
        head.next.next.prev = head.next;
        head.next.next.next = new DNode(3);
        head.next.next.next.prev = head.next.next;

        // إزالة المكررات
        Q10_RemoveDuplicates.removeDuplicates(head);

        // الطباعة بالعكس
        System.out.print("Reverse traversal: ");
        Q11_ReverseTraversal.printReverse(head);

        System.out.println();

        // البحث
        System.out.println("Search 2: " + Q12_Search.search(head, 2));
    }
}

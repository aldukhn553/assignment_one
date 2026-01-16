package circular;

public class CircularMain {
    public static void main(String[] args) {
        // إنشاء قائمة دائرية: 1 -> 2 -> 3 -> 4 -> back to 1
        CNode head = new CNode(1);
        head.next = new CNode(2);
        head.next.next = new CNode(3);
        head.next.next.next = new CNode(4);
        head.next.next.next.next = head;

        // إدراج عنصر
        head = Q13_InsertAtPosition.insertAt(head, 5, 2);

        // حذف عنصر
        head = Q14_DeleteAtPosition.deleteAt(head, 3);

        // البحث
        System.out.println("Search 3: " + Q15_Search.search(head, 3));

        // التقسيم إلى نصفين
        CNode[] halves = Q16_SplitList.split(head);
        System.out.println("First half head: " + halves[0].data);
        System.out.println("Second half head: " + halves[1].data);
    }
}


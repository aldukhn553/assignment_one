package singly;

public class SinglyMain {



    public static void main(String[] args) {

        Node head = new Node(10);
        head.next = new Node(20);
        head.next.next = new Node(30);
        head.next.next.next = new Node(40);

        // اختبار الدوران
        head = Q6_RotateRight.rotate(head, 1);

        // اختبار البحث
        System.out.println("Index of 20: " + Q7_SearchPosition.search(head, 20));

        // اختبار الحذف
        head = Q9_RemoveAtPosition.removeAt(head, 2);

        // طباعة القائمة بعد الحذف
        Node temp = head;
        System.out.print("List after deletion: ");
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }
}

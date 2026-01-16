package array;

public class Q4_ReverseArray {

    /*
     * Q4: Reverse Array
     * الهدف: عكس ترتيب عناصر المصفوفة
     */


        public static void reverse(int[] arr) {
            for (int i = 0; i < arr.length / 2; i++) {
                int temp = arr[i];
                arr[i] = arr[arr.length - i - 1];
                arr[arr.length - i - 1] = temp;
            }
        }
    }



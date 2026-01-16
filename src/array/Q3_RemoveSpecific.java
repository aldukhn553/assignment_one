package array;

public class Q3_RemoveSpecific {

    /*
     * Q3: Remove Specific Element
     * الهدف: حذف عنصر معين من المصفوفة
     */


        public static int[] removeSpecific(int[] arr, int key) {
            int count = 0;
            for (int x : arr) if (x == key) count++;

            int[] newArr = new int[arr.length - count];
            int j = 0;
            for (int x : arr) if (x != key) newArr[j++] = x;

            return newArr;
        }
    }



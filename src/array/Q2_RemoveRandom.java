package array;
import java.util.Random;
public class Q2_RemoveRandom {


    /*
     * Q2: Remove Random Element
     * الهدف: حذف عنصر عشوائي من المصفوفة
     */


        public static int[] removeRandom(int[] arr) {
            Random r = new Random();
            int index = r.nextInt(arr.length); // اختيار index عشوائي

            int[] newArr = new int[arr.length - 1];
            int j = 0;

            for (int i = 0; i < arr.length; i++) {
                if (i != index) {
                    newArr[j++] = arr[i]; // نسخ كل العناصر ماعدا العشوائي
                }
            }
            return newArr;
        }
    }



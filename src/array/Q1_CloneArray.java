package array;

public class Q1_CloneArray {

    /*
     * Q1: Clone Array
     * الهدف: إنشاء نسخة من مصفوفة بدون التأثير على الأصل
     */


        public static int[] cloneArray(int[] arr) {
            return arr.clone(); // استخدام دالة clone الجاهزة
        }
    }



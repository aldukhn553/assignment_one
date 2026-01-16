package array;

public class ArrayMain {



        public static void main(String[] args) {
            int[] arr = {1, 2, 3, 4, 5};

            // اختبار Q1: Clone
            int[] cloned = Q1_CloneArray.cloneArray(arr);

            // اختبار Q2: Remove Random
            cloned = Q2_RemoveRandom.removeRandom(cloned);

            // اختبار Q3: Remove Specific
            cloned = Q3_RemoveSpecific.removeSpecific(cloned, 3);

            // اختبار Q4: Reverse
            Q4_ReverseArray.reverse(cloned);

            // طباعة النتيجة النهائية
            System.out.print("Final Array: ");
            for (int x : cloned)
                System.out.print(x + " ");
        }
    }



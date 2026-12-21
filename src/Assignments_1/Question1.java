import java.util.Arrays;
import java.util.Random;

public class Assignments_1 {

    // السؤال 1: اكتب برنامجاً لنسخ مصفوفة (Clone an array)
    public static int[] cloneArray(int[] arr) {
        return arr.clone();
    }

    // السؤال 2: اكتب برنامجاً بلغة جافا لحذف عنصر عشوائي من مصفوفة
    public static int[] removeRandomElement(int[] arr) {
        if (arr == null || arr.length == 0) {
            return new int[0];
        }

        Random rand = new Random();
        int indexToRemove = rand.nextInt(arr.length);
        System.out.println("العنصر العشوائي المحذوف (index " + indexToRemove + "): " + arr[indexToRemove]);

        int[] result = new int[arr.length - 1];
        for (int i = 0, j = 0; i < arr.length; i++) {
            if (i != indexToRemove) {
                result[j++] = arr[i];
            }
        }
        return result;
    }

    // السؤال 3: اكتب برنامجاً بلغة جافا لحذف عنصر محدد من مصفوفة
    public static int[] removeSpecificElement(int[] arr, int target) {
        int count = 0;
        for (int value : arr) {
            if (value == target) {
                count++;
            }
        }

        if (count == 0) {
            return arr.clone();
        }

        int[] result = new int[arr.length - count];
        int j = 0;
        for (int value : arr) {
            if (value != target) {
                result[j++] = value;
            }
        }
        return result;
    }

    // السؤال 4: اكتب برنامجاً بلغة جافا لعكس ترتيب عناصر مصفوفة
    public static void reverseArray(int[] arr) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }

    public static void main(String[] args) {
        int[] original = {10, 20, 30, 40, 50};
        System.out.println("المصفوفة الأصلية: " + Arrays.toString(original));

        // اختبار السؤال 1
        int[] cloned = cloneArray(original);
        System.out.println("السؤال 1 - نسخة المصفوفة: " + Arrays.toString(cloned));

        // اختبار السؤال 2
        int[] afterRandomRemove = removeRandomElement(original);
        System.out.println("السؤال 2 - بعد حذف عنصر عشوائي: " + Arrays.toString(afterRandomRemove));

        // اختبار السؤال 3
        int[] afterSpecificRemove = removeSpecificElement(original, 30);
        System.out.println("السؤال 3 - بعد حذف العنصر 30: " + Arrays.toString(afterSpecificRemove));

        // اختبار السؤال 4
        int[] reversed = original.clone();
        reverseArray(reversed);
        System.out.println("السؤال 4 - المصفوفة المعكوسة: " + Arrays.toString(reversed));
    }
}
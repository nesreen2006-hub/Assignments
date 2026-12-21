import java.util.Arrays;
import java.util.Random;

public class Assignments_2 {

    // عقدة القائمة المرتبطة الأحادية (Singly Linked List Node)
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // ==================== أسئلة المصفوفات (1 - 4) ====================

    // السؤال 1: اكتب برنامجاً لنسخ مصفوفة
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

    // ==================== أسئلة القوائم المرتبطة (5 - 9) ====================

    // السؤال 5: اكتب دالة لدمج قائمتين مرتبطتين معاً
    public static Node concatenate(Node head1, Node head2) {
        if (head1 == null) {
            return head2;
        }
        Node current = head1;
        while (current.next != null) {
            current = current.next;
        }
        current.next = head2;
        return head1;
    }

    // السؤال 6: اكتب دالة لتدوير قائمة مرتبطة إلى اليمين بمقدار k خانات، حيث k عدد صحيح غير سالب
    public static Node rotateRight(Node head, int k) {
        if (head == null || head.next == null || k <= 0) {
            return head;
        }

        // حساب طول القائمة والوصول إلى آخر عقدة
        int length = 1;
        Node tail = head;
        while (tail.next != null) {
            tail = tail.next;
            length++;
        }

        k = k % length;
        if (k == 0) {
            return head;
        }

        // جعلها دائرية مؤقتاً ثم قطعها عند الموضع الجديد
        tail.next = head;
        int stepsToNewTail = length - k;
        Node newTail = head;
        for (int i = 1; i < stepsToNewTail; i++) {
            newTail = newTail.next;
        }

        Node newHead = newTail.next;
        newTail.next = null;
        return newHead;
    }

    // السؤال 7: اكتب دالة للبحث عن عنصر في قائمة مرتبطة أحادية وإرجاع موقعه (يبدأ من 1)
    public static int searchPosition(Node head, int target) {
        int position = 1;
        Node current = head;
        while (current != null) {
            if (current.data == target) {
                return position;
            }
            position++;
            current = current.next;
        }
        return -1; // غير موجود
    }

    // السؤال 8: اكتب دالة لإيجاد فهرس (index) قيمة معطاة في قائمة مرتبطة، وإذا لم توجد أرجع -1 (يبدأ من 0)
    public static int findIndex(Node head, int target) {
        int index = 0;
        Node current = head;
        while (current != null) {
            if (current.data == target) {
                return index;
            }
            index++;
            current = current.next;
        }
        return -1;
    }

    // السؤال 9: اكتب دالة لحذف عقدة من موقع محدد في قائمة مرتبطة أحادية (يبدأ من 1)
    public static Node removeAtPosition(Node head, int position) {
        if (head == null || position <= 0) {
            return head;
        }
        if (position == 1) {
            return head.next;
        }

        Node current = head;
        for (int i = 1; i < position - 1 && current != null; i++) {
            current = current.next;
        }

        if (current != null && current.next != null) {
            current.next = current.next.next;
        }
        return head;
    }

    // دوال مساعدة لإنشاء وطباعة القائمة المرتبطة
    public static Node buildList(int... values) {
        if (values.length == 0) return null;
        Node head = new Node(values[0]);
        Node current = head;
        for (int i = 1; i < values.length; i++) {
            current.next = new Node(values[i]);
            current = current.next;
        }
        return head;
    }

    public static void printList(Node head) {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        // اختبار أسئلة المصفوفات
        int[] original = {10, 20, 30, 40, 50};
        System.out.println("المصفوفة الأصلية: " + Arrays.toString(original));
        System.out.println("السؤال 1: " + Arrays.toString(cloneArray(original)));
        System.out.println("السؤال 2: " + Arrays.toString(removeRandomElement(original)));
        System.out.println("السؤال 3: " + Arrays.toString(removeSpecificElement(original, 30)));
        int[] reversed = original.clone();
        reverseArray(reversed);
        System.out.println("السؤال 4: " + Arrays.toString(reversed));

        System.out.println("----------------------------------------");

        // اختبار السؤال 5: دمج قائمتين
        Node list1 = buildList(1, 2, 3);
        Node list2 = buildList(4, 5, 6);
        Node merged = concatenate(list1, list2);
        System.out.print("السؤال 5 - بعد الدمج: ");
        printList(merged);

        // اختبار السؤال 6: تدوير إلى اليمين بمقدار k
        Node rotated = rotateRight(buildList(1, 2, 3, 4, 5), 2);
        System.out.print("السؤال 6 - بعد التدوير (k=2): ");
        printList(rotated);

        // اختبار السؤال 7: البحث عن موقع عنصر
        Node searchList = buildList(10, 20, 30, 40);
        System.out.println("السؤال 7 - موقع العنصر 30: " + searchPosition(searchList, 30));

        // اختبار السؤال 8: إيجاد فهرس قيمة
        System.out.println("السؤال 8 - فهرس القيمة 40: " + findIndex(searchList, 40));
        System.out.println("السؤال 8 - فهرس قيمة غير موجودة (99): " + findIndex(searchList, 99));

        // اختبار السؤال 9: حذف عنصر من موقع محدد
        Node afterDelete = removeAtPosition(buildList(10, 20, 30, 40, 50), 3);
        System.out.print("السؤال 9 - بعد حذف الموقع 3: ");
        printList(afterDelete);
    }
}
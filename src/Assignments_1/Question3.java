import java.util.Arrays;
import java.util.HashSet;
import java.util.Random;

public class Assignment_1 {

    // عقدة القائمة المرتبطة الأحادية (Singly Linked List Node)
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // عقدة القائمة المرتبطة المزدوجة (Doubly Linked List Node)
    static class DNode {
        int data;
        DNode prev;
        DNode next;

        DNode(int data) {
            this.data = data;
            this.prev = null;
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

    // ==================== أسئلة القوائم المرتبطة الأحادية (5 - 9) ====================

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

    // السؤال 7: اكتب دالة للبحث عن عنصر في قائمة مرتبطة أحادية وإرجاع موقعه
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
        return -1;
    }

    // السؤال 8: اكتب دالة لإيجاد فهرس قيمة معطاة في قائمة مرتبطة، وإذا لم توجد أرجع -1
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

    // السؤال 9: اكتب دالة لحذف عقدة من موقع محدد في قائمة مرتبطة أحادية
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

    // ==================== أسئلة القوائم المرتبطة المزدوجة (10 - 12) ====================

    // السؤال 10: اكتب دالة لإزالة العناصر المكررة من قائمة مرتبطة مزدوجة
    public static DNode removeDuplicatesDoubly(DNode head) {
        if (head == null) {
            return null;
        }
        HashSet<Integer> seen = new HashSet<>();
        DNode current = head;

        while (current != null) {
            if (seen.contains(current.data)) {
                DNode nextNode = current.next;
                if (current.prev != null) {
                    current.prev.next = current.next;
                }
                if (current.next != null) {
                    current.next.prev = current.prev;
                }
                current = nextNode;
            } else {
                seen.add(current.data);
                current = current.next;
            }
        }
        return head;
    }

    // السؤال 11: اكتب دالة للمرور على قائمة مرتبطة مزدوجة بالعكس وطباعة جميع العناصر
    public static void traverseDoublyReverse(DNode head) {
        if (head == null) {
            System.out.println("القائمة فارغة");
            return;
        }
        DNode tail = head;
        while (tail.next != null) {
            tail = tail.next;
        }
        while (tail != null) {
            System.out.print(tail.data);
            if (tail.prev != null) {
                System.out.print(" <-> ");
            }
            tail = tail.prev;
        }
        System.out.println();
    }

    // السؤال 12: اكتب دالة للبحث عن عنصر في قائمة مرتبطة مزدوجة (ترجع موقعه بدءاً من 1 أو -1)
    public static int searchDoubly(DNode head, int target) {
        int position = 1;
        DNode current = head;
        while (current != null) {
            if (current.data == target) {
                return position;
            }
            position++;
            current = current.next;
        }
        return -1;
    }

    // ==================== أسئلة القوائم المرتبطة الدائرية (13 - 16) ====================

    // السؤال 13: اكتب دالة لإدراج عقدة في موقع محدد داخل قائمة مرتبطة دائرية (يبدأ من 1)
    public static Node insertCircularAtPosition(Node head, int data, int position) {
        Node newNode = new Node(data);

        if (position <= 1 || head == null) {
            if (head == null) {
                newNode.next = newNode;
                return newNode;
            }
            Node tail = head;
            while (tail.next != head) {
                tail = tail.next;
            }
            newNode.next = head;
            tail.next = newNode;
            return newNode;
        }

        Node current = head;
        for (int i = 1; i < position - 1 && current.next != head; i++) {
            current = current.next;
        }
        newNode.next = current.next;
        current.next = newNode;
        return head;
    }

    // السؤال 14: اكتب دالة لحذف عقدة من موقع محدد في قائمة مرتبطة دائرية (يبدأ من 1)
    public static Node deleteCircularAtPosition(Node head, int position) {
        if (head == null || position <= 0) {
            return head;
        }

        // إذا كانت القائمة تحتوي على عقدة واحدة فقط
        if (head.next == head) {
            return (position == 1) ? null : head;
        }

        // حذف الرأس
        if (position == 1) {
            Node tail = head;
            while (tail.next != head) {
                tail = tail.next;
            }
            head = head.next;
            tail.next = head;
            return head;
        }

        Node current = head;
        for (int i = 1; i < position - 1 && current.next != head; i++) {
            current = current.next;
        }

        if (current.next != head) {
            current.next = current.next.next;
        }
        return head;
    }

    // السؤال 15: اكتب دالة للبحث عن عنصر في قائمة مرتبطة دائرية (ترجع موقعه بدءاً من 1 أو -1)
    public static int searchCircular(Node head, int target) {
        if (head == null) {
            return -1;
        }
        int position = 1;
        Node current = head;
        do {
            if (current.data == target) {
                return position;
            }
            position++;
            current = current.next;
        } while (current != head);

        return -1;
    }

    // السؤال 16: اكتب دالة لتقسيم قائمة مرتبطة دائرية إلى نصفين
    public static Node[] splitCircularList(Node head) {
        Node[] halves = new Node[2];
        if (head == null) {
            return halves;
        }
        if (head.next == head) {
            halves[0] = head;
            halves[1] = null;
            return halves;
        }

        Node slow = head;
        Node fast = head;

        while (fast.next != head && fast.next.next != head) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // إذا كان عدد العقد زوجياً، حرّك fast إلى آخر عقدة
        if (fast.next.next == head) {
            fast = fast.next;
        }

        Node head1 = head;
        Node head2 = slow.next;

        // إغلاق النصف الثاني ليصبح دائرياً
        fast.next = head2;
        // إغلاق النصف الأول ليصبح دائرياً
        slow.next = head1;

        halves[0] = head1;
        halves[1] = head2;
        return halves;
    }

    // ==================== دوال مساعدة للطباعة والاختبار ====================

    public static DNode buildDoublyList(int... values) {
        if (values.length == 0) return null;
        DNode head = new DNode(values[0]);
        DNode current = head;
        for (int i = 1; i < values.length; i++) {
            DNode node = new DNode(values[i]);
            current.next = node;
            node.prev = current;
            current = node;
        }
        return head;
    }

    public static void printDoublyList(DNode head) {
        DNode current = head;
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) System.out.print(" <-> ");
            current = current.next;
        }
        System.out.println();
    }

    public static Node buildCircularList(int... values) {
        if (values.length == 0) return null;
        Node head = new Node(values[0]);
        Node current = head;
        for (int i = 1; i < values.length; i++) {
            current.next = new Node(values[i]);
            current = current.next;
        }
        current.next = head;
        return head;
    }

    public static void printCircularList(Node head) {
        if (head == null) {
            System.out.println("فارغة");
            return;
        }
        Node current = head;
        do {
            System.out.print(current.data + " -> ");
            current = current.next;
        } while (current != head);
        System.out.println("(يعود إلى " + head.data + ")");
    }

    public static void main(String[] args) {
        // اختبار السؤال 10: إزالة المكرر من قائمة مزدوجة
        DNode dList = buildDoublyList(10, 20, 10, 30, 20, 40);
        dList = removeDuplicatesDoubly(dList);
        System.out.print("السؤال 10 - بعد إزالة المكرر: ");
        printDoublyList(dList);

        // اختبار السؤال 11: طباعة قائمة مزدوجة بالعكس
        System.out.print("السؤال 11 - الطباعة بالعكس: ");
        traverseDoublyReverse(dList);

        // اختبار السؤال 12: البحث في قائمة مزدوجة
        System.out.println("السؤال 12 - موقع العنصر 30: " + searchDoubly(dList, 30));

        // اختبار السؤال 13: إدراج في قائمة دائرية
        Node cList = buildCircularList(1, 2, 4, 5);
        cList = insertCircularAtPosition(cList, 3, 3);
        System.out.print("السؤال 13 - بعد إدراج 3 في الموقع 3: ");
        printCircularList(cList);

        // اختبار السؤال 14: حذف من قائمة دائرية
        cList = deleteCircularAtPosition(cList, 2);
        System.out.print("السؤال 14 - بعد حذف الموقع 2: ");
        printCircularList(cList);

        // اختبار السؤال 15: البحث في قائمة دائرية
        System.out.println("السؤال 15 - موقع العنصر 5: " + searchCircular(cList, 5));

        // اختبار السؤال 16: تقسيم قائمة دائرية إلى نصفين
        Node[] halves = splitCircularList(buildCircularList(10, 20, 30, 40, 50, 60));
        System.out.print("السؤال 16 - النصف الأول: ");
        printCircularList(halves[0]);
        System.out.print("السؤال 16 - النصف الثاني: ");
        printCircularList(halves[1]);
    }
}
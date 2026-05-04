//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

public class Practical123{
   //Question 1
    public static void print(int[] heap) {
        if (heap == null || heap.length <= 1) {
            System.out.println("Heap is empty.");
            return;
        }

        int n = heap.length - 1; // number of elements (1-indexed)

        for (int i = 1; i <= n; i++) {
            int c1 = 3 * i - 1;
            int c2 = 3 * i;
            int c3 = 3 * i + 1;

            StringBuilder sb = new StringBuilder();
            sb.append("Node ").append(heap[i]).append(" -> ");

            boolean hasChildren = false;

            if (c1 <= n) {
                sb.append(heap[c1]);
                hasChildren = true;
            }
            if (c2 <= n) {
                sb.append(", ").append(heap[c2]);
                hasChildren = true;
            }
            if (c3 <= n) {
                sb.append(", ").append(heap[c3]);
                hasChildren = true;
            }

            if (hasChildren) {
                System.out.println(sb.toString());
            }
            // Leaf nodes (no children) are not printed
        }
    }

   //Question 2
    public static int validate(int[] heap) {
        if (heap == null || heap.length <= 2) {
            // 0 or 1 element (remembering index 0 is unused) — trivially valid
            return 1;
        }

        int n = heap.length - 1;

        if (isMinHeap(heap, n) || isMaxHeap(heap, n)) {
            return 1;
        }
        return -1;
    }

    /** Checks if the heap satisfies the min-heap property (parent <= all children). */
    private static boolean isMinHeap(int[] heap, int n) {
        for (int i = 1; i <= n; i++) {
            int c1 = 3 * i - 1;
            int c2 = 3 * i;
            int c3 = 3 * i + 1;

            if (c1 <= n && heap[i] > heap[c1]) return false;
            if (c2 <= n && heap[i] > heap[c2]) return false;
            if (c3 <= n && heap[i] > heap[c3]) return false;
        }
        return true;
    }

    /** Checks if the heap satisfies the max-heap property (parent >= all children). */
    private static boolean isMaxHeap(int[] heap, int n) {
        for (int i = 1; i <= n; i++) {
            int c1 = 3 * i - 1;
            int c2 = 3 * i;
            int c3 = 3 * i + 1;

            if (c1 <= n && heap[i] < heap[c1]) return false;
            if (c2 <= n && heap[i] < heap[c2]) return false;
            if (c3 <= n && heap[i] < heap[c3]) return false;
        }
        return true;
    }


    public static void main(String[] args) {

        int[] minHeap = {0, 1, 2, 3, 4, 5, 6, 7};
        System.out.println("Min-Heap ");
        print(minHeap);
        System.out.println("Validate: " + validate(minHeap)); // Expected: 1

        System.out.println();

        int[] maxHeap = {0, 10, 9, 8, 7, 6, 5, 4, 3, 2, 1};
        System.out.println(" Max-Heap ");
        print(maxHeap);
        System.out.println("Validate: " + validate(maxHeap)); // Expected: 1

        System.out.println();


        int[] invalid = {0, 5, 2, 3, 10, 1, 6, 4};
        System.out.println(" Invalid Heap ");
        print(invalid);
        System.out.println("Validate: " + validate(invalid)); // Expected: -1

        System.out.println();


        int[] single = {0, 42};
        System.out.println(" Single Element ");
        print(single);
        System.out.println("Validate: " + validate(single)); // Expected: 1

        System.out.println();

        int[] dups = {0, -5, -5, -3, -2, -1, 0, 0};
        System.out.println(" Duplicates & Negatives (min-heap) ");
        print(dups);
        System.out.println("Validate: " + validate(dups)); // Expected: 1

        System.out.println();

        System.out.println(" Empty Array ");
        print(new int[]{0});
        System.out.println("Validate empty: " + validate(new int[]{0})); // Expected: 1
        System.out.println("Validate null:  " + validate(null));          // Expected: 1
    }
}
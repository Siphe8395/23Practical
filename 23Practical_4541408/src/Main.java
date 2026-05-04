//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static int printHeap(int[] heap, int size) {
        int level = 0;
        int nodesInLevel = 1;
        for (int i = 0; i < size; i++) {
            System.out.print(heap[i] + " ");
            if (i == nodesInLevel - 1) { // Current level is full
                System.out.println();
                level++;
                nodesInLevel += Math.pow(2, level);
            }
        }
        return level;
    }
    public static int validate(int[] heap) {
        int size = heap.length;
        // Check only internal nodes
        for (int i = 0; i <= (size - 2) / 2; i++) {
            int left = 2 * i + 1;
            int right = 2 * i + 2;

            // If left child is greater than parent
            if (left < size && heap[left] > heap[i]) return -1;

            // If right child is greater than parent
            if (right < size && heap[right] > heap[i]) return -1;
        }
        return 1;
    }
    public static void main(String[] args) {
        int[] numbers = {1,2,3,4};
        int size = numbers.length;
         int Heap = printHeap(numbers,size);
        System.out.println(Heap);
        int results = validate(numbers);
        System.out.println(results);
    }


}
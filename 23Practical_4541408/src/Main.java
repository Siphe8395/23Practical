//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

    }
    public void printHeap(int[] heap, int size) {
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
    }

    public int[] validate(int[] heap ){

    }
}
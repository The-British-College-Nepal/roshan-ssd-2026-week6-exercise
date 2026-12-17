
package collections;

import java.util.Stack;

/**
 * Sorts integers using a two-stack sorting algorithm.
 */
public class NumberSorter {

    /**
     * Sorts an array of integers in ascending or descending order.
     *
     * @param numbers the array of integers to sort
     * @param ascending true for ascending order, false for descending order
     */
    public void sort(int[] numbers, boolean ascending) {

        // Create two stacks
        Stack<Integer> srcStack = new Stack<>();
        Stack<Integer> destStack = new Stack<>();

        // Push all integers from the array onto srcStack
        for (int number : numbers) {
            srcStack.push(number);
        }

        // Process all elements from srcStack
        while (!srcStack.isEmpty()) {

            // Remove the top element
            int next = srcStack.pop();

            // Move out-of-order elements back to srcStack
            while (!destStack.isEmpty()
                    && ((ascending && destStack.peek() > next)
                    || (!ascending && destStack.peek() < next))) {

                srcStack.push(destStack.pop());
            }

            // Push the current element onto destStack
            destStack.push(next);
        }

        // Print sorted contents on a single line
        System.out.print("Sorted: ");

        for (int i = 0; i < destStack.size(); i++) {
            System.out.print(destStack.get(i));

            if (i < destStack.size() - 1) {
                System.out.print(" ");
            }
        }

        System.out.println();
    }
}

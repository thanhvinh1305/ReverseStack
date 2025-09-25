package stack;

import java.util.Stack;

public class ReverseArray {
    public static void main(String[] args) {
        int[] a = {1,2,3,4,5};
        Stack<Integer> stack = new Stack<>();
        for ( int value : a ) {
            stack.push(value);
        }
        for (int i = 0; i < a.length ; i++) {
            a[i] = stack.pop();
        }
        for (int v : a ) {
            System.out.print(v + " ");
        }
    }
}

package stack;

import java.util.Stack;

public class ReverseArray1 {
    public static void main(String[] args) {
        String[] a = {"Tom", "Peter","Jerry","Jimmy"};
        Stack<String> stack = new Stack<>();
        for (int i = 0; i < a.length; i++) {
            stack.push(a[i]);
        }
        for (int i = 0; i < a.length; i++) {
            a[i] = stack.pop();
        }
        for (int i = 0; i < a.length; i++) {
            System.out.println(a[i]);
        }
    }
}

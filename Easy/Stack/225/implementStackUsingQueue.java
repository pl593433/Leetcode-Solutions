
 import java.util.*;

 class MyStack {
    Queue<Integer> Queue1, Queue2;

    public MyStack() {
        Queue1 = new LinkedList<>();
        Queue2 = new LinkedList<>();
    }

    public void push(int x) {
        Queue2.add(x);
        while (!Queue1.isEmpty()) {
            Queue2.add(Queue1.poll());
        }
        Queue<Integer> temp = Queue1;
        Queue1 = Queue2;
        Queue2 = temp;
    }

    public int pop() {
        return Queue1.poll();
    }

    public int top() {
        return Queue1.peek();
    }

    public boolean empty() {
        return Queue1.isEmpty();
    }
}



public class implementStackUsingQueue {
   

    public static void main(String[] args) {
        MyStack stack = new MyStack();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Top element: " + stack.top());      // Output: 30
        System.out.println("Popped element: " + stack.pop());   // Output: 30
        System.out.println("Top after pop: " + stack.top());    // Output: 20
        System.out.println("Is stack empty? " + stack.empty()); // Output: false
    }
}


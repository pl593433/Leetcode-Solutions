    import java.util.Stack;


public class implementQueueUsingStack {


    private Stack<Integer> s1;
    private Stack<Integer> s2;

    public implementQueueUsingStack() {
        s1 = new Stack<>();
        s2 = new Stack<>();
    }

    // Push element x to the back of queue - O(n)
    public void push(int x) {
        while (!s1.isEmpty()) {
            s2.push(s1.pop());
        }
        s1.push(x);
        while (!s2.isEmpty()) {
            s1.push(s2.pop());
        }
    }

    // Removes the element from in front of queue and returns it - O(1)
    public int pop() {
        return s1.pop();
    }

    // Get the front element - O(1)
    public int peek() {
        return s1.peek();
    }

    // Returns whether the queue is empty - O(1)
    public boolean empty() {
        return s1.isEmpty();
    }

    public static void main(String[] args) {
        implementQueueUsingStack queue = new implementQueueUsingStack();
        queue.push(10);
        queue.push(20);
        queue.push(30);

        System.out.println("Front element (peek): " + queue.peek()); // 10
        System.out.println("Removed element (pop): " + queue.pop()); // 10
        System.out.println("New front element: " + queue.peek());    // 20
        System.out.println("Is queue empty?: " + queue.empty());     // false
    }
}



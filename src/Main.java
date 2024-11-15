import java.util.LinkedList;
import java.util.Queue;

class StackOnQueue {
    private Queue<Integer> queue1;
    private Queue<Integer> queue2;
    private int top;

    public StackOnQueue() {
        queue1 = new LinkedList<>();
        queue2 = new LinkedList<>();
    }

    public void push(int x) {
        queue1.add(x);
        top = x;
    }

    public int pop() {
        while (queue1.size() > 1) {
            top = queue1.remove();
            queue2.add(top);
        }

        int result = queue1.remove();
        Queue<Integer> temp = queue1;
        queue1 = queue2;
        queue2 = temp;

        return result;
    }

    public int top() {
        return top;
    }

    public boolean empty() {
        return queue1.isEmpty();
    }
}

class Test {
    public void start() {
        StackOnQueue stack = new StackOnQueue();

        stack.push(1);
        stack.push(2);
        stack.push(3);

        System.out.println("Pop:" + stack.pop());
        System.out.println("Top:" + stack.top());
        System.out.println("Is empty:" + stack.empty());
    }
}

public class Main {
    public static void main(String[] args) {
        Test test = new Test();
        test.start();
    }
}
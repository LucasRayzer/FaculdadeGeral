package stack;

import queue.LinkedQueue;

public class QueueStack <E> implements Stack<E>{

        public LinkedQueue<E> stack = new LinkedQueue<>();

    @Override
    public int size() {
        return stack.size();
    }

    @Override
    public boolean isEmpty() {
        return stack.isEmpty();
    }

    @Override
    public void push(E e) {
        stack.enqueue(e);
    }

    @Override
    public E top() {
        return stack.dequeue();
    }

    @Override
    public E pop() {
        return stack.first();
    }

    @Override
    public String toString() {
        return stack.toString();
    }
}

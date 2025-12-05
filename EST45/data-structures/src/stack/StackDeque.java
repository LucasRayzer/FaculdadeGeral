package stack;

import deque.LinkedDeque;

public class StackDeque<E> implements Stack<E> {

    public LinkedDeque<E> stack = new LinkedDeque<>();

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
        stack.addFirst(e);
    }

    @Override
    public E top() {
        return stack.removeLast();
    }

    @Override
    public E pop() {
        return stack.last();
    }

    @Override
    public String toString() {
        return stack.toString();
    }
}

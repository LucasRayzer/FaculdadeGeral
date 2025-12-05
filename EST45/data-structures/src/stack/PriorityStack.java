package stack;

import priority_queue.ArrayPriorityQueue;

public class PriorityStack <E> implements Stack<E>{

    private ArrayPriorityQueue<Integer,E> stack=  new ArrayPriorityQueue<>();

    private int minKey =0;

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
    stack.insert(minKey,e);
    --minKey;
    }

    @Override
    public E top() {
        return stack.min().getValue();
    }

    @Override
    public E pop() {
        E aux = stack.min().getValue();
        stack.removeMin();
        ++minKey;
        return aux;

    }

    @Override
    public String toString() {
        return stack.toString();
    }
}

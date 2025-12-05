package deque;

import queue.Queue;

public class QueueDeque <E> implements Queue<E> {

    private Deque<E> QueueDeque = new LinkedDeque<>();

    @Override
    public int size() {
        return QueueDeque.size();
    }

    @Override
    public boolean isEmpty() {
        return QueueDeque.isEmpty();
    }

    @Override
    public void enqueue(E e) {
     QueueDeque.addFirst(e);
    }

    @Override
    public E first() {
        return QueueDeque.first();
    }

    @Override
    public E dequeue() {
    return QueueDeque.removeFirst();
    }
    public String toString() { return QueueDeque.toString(); }
}


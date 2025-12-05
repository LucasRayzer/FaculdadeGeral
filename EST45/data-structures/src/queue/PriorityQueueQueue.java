package queue;

import priority_queue.ArrayPriorityQueue;

public class PriorityQueueQueue<E> implements Queue<E>{

    private ArrayPriorityQueue<Integer,E> queue =  new ArrayPriorityQueue<>();

    int maxKey = 0;

    @Override
    public int size() {
        return queue.size();
    }

    @Override
    public boolean isEmpty() {
        return queue.isEmpty();
    }
   //
    @Override
    public void enqueue(E e) {
    queue.insert(maxKey, e);
    ++maxKey;
    }

    @Override
    public E first() {
        return queue.min().getValue();
    }

    @Override
    public E dequeue() {
        E aux = queue.min().getValue();
        queue.removeMin();
        return aux;
    }

    @Override
    public String toString() {
        return queue.toString();
    }
}

package deque;

import base.DoublyLinkedList;
import base.SinglyLinkedList;
import org.w3c.dom.Node;
import queue.Queue;
import stack.LinkedStack;
import stack.Stack;

public class StackDeque<E> implements Stack<E> {

    private LinkedDeque<E> listStack = new LinkedDeque<>();


    @Override
    public int size() {
        return listStack.size();
    }

    @Override
    public boolean isEmpty() {
        return listStack.isEmpty();
    }

    @Override
    public void push(E e) {
    listStack.addLast(e);
    }

    @Override
    public E top() {
        return listStack.last();
    }

    @Override
    public E pop() {
        return listStack.removeLast();

    }
    public String toString() {
       return listStack.toString();
    }
}

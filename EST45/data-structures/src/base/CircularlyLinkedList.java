package base;

import utils.Point;

import java.util.List;

public class CircularlyLinkedList<E> {
	
	private static class Node<E> {
		private E element;
		private Node<E> next;
		
		public Node(E e, Node<E> n) {
			element = e;
			next = n;
		}
		
		public E getElement() { return element; }
		public Node<E> getNext() { return next; }
		public void setNext(Node<E> n) { next = n; }
	}
	
	private Node<E> tail = null;
	private int size = 0;
	
	//public int size() { return size; }
	public boolean isEmpty() { return size() == 0; }
	
	
	public E first() {
		if (isEmpty()) return null;
		return tail.getNext().getElement();
	}
	
	public E last() {
		if (isEmpty()) return null;
		return tail.getElement();
	}
	
	public void rotate() {
		if (tail != null)
		tail = tail.getNext();
	}
	// 3.7
	public int size() {
		if (tail == null) {
			return 0;
		} else {
			int size = 0;  // Inicialize size com 0
			Node<E> walk = tail.getNext();  // Comece com o primeiro nó
			do {
				size++;
				walk = walk.getNext();  // Avance para o próximo nó
			} while (walk != tail.getNext());  // Continue até voltar ao início
			return size;
		}
	}
	//3.8
	 public boolean comp(CircularlyLinkedList<Point>list2) {

			boolean verify = false;
			if(toString().equals(list2.toString())){
				verify = true;
			}
		return verify;

	 }

	
	public void addFirst(E e) {
		if (size() == 0) {
			tail = new Node<>(e, null);
			tail.setNext(tail);
		} else {
			tail.setNext(new Node<>(e, tail.getNext()));
		}
		size++;
	}

	public void addLast(E e) {
		addFirst(e);
		rotate();
	}

	public E removeFirst() {
		if (isEmpty()) return null;
		Node<E> head = tail.getNext();
		if (head == tail) tail = null;
		else tail.setNext(head.getNext());
		size--;
		return head.getElement();
	}
	
	public String toString() {
		if (tail == null) return "()";
		StringBuilder sb = new StringBuilder("(");
		Node<E> walk = tail;
		do {
			walk = walk.getNext();
			sb.append(walk.getElement());
			if (walk != tail)
				sb.append(", ");
		} while (walk != tail);
		sb.append(")");
		return sb.toString();
	
	}
}
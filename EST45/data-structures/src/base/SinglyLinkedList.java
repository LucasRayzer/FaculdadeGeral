package base;

public class SinglyLinkedList<E> {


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
	
	private Node<E> head = null;
	private Node<E> tail = null;
	private int size = 0;
	
	//public int size() { return size() }
	public boolean isEmpty() { return size() == 0; }
	//3.2
	public int size(){
			if (head == null){return 0;}

			int sizeN = 0;
			Node<E> walker = head;

			while(walker != null) {
				sizeN++;
				walker = walker.getNext();
			} 		
			
			return sizeN;
	}
	// 3.3 - 1 - A partir do nodo, retornar o penúltimo elemento
	public E secondToLast() {
		return secondToLastNode().getElement();
	}

	// Exercício 3.3 (Solução 3.3)
	// Proponha um algoritmo para encontrar o penúltimo nodo em uma lista simplesmente encadeada na qual
	// o último nodo possui uma referência nula no campo next.
	public Node<E> secondToLastNode() {
		Node<E> walk = head;

		while(walk.getNext().getNext() != null) {
			walk = walk.getNext();
		}

		return walk;
	}
	public E first() {
		if (isEmpty()) return null;
		return head.getElement();
	}
	
	public E last() {
		if (isEmpty()) return null;
		return tail.getElement();
	}
	
	public void addFirst(E e) {
		head = new Node<>(e, head);
		if (size() == 1)
			tail = head;
		size++;
	}
	
	public void addLast(E e) {
		Node<E> newest = new Node<>(e, null);
		if (isEmpty())
			head = newest;
		else
			tail.setNext(newest);
		tail = newest;
		size++;
	}
	
	public E removeFirst() {
		if (isEmpty()) return null;
		E answer = head.getElement();
		head = head.getNext();
		size--;
		if (size() == 1)
			tail = null;
		return answer;
	}
	//3.4
	public E removeLast(){
		if(isEmpty()) return null;
		E lastRemoved = tail.getElement();
		Node<E> walk = head;
		while(walk != null){
			if(walk.getNext()==tail){
			walk.setNext(null);
			tail = walk;
		}
			walk = walk.getNext();
		}
		return lastRemoved;
	}
	/*
	public String concatanator(SinglyLinkedList<Point>list2){

		StringBuilder sb = new StringBuilder("(");

		Node<E> walk = head;
		Node<E> walk2 = (Node<E>)list2.head;
		while (walk != null) {
			sb.append(walk.getElement());
			if (walk != tail)
				sb.append(", ");
			walk = walk.getNext();
		}
		sb.append(")");
		StringBuilder sb2 = new StringBuilder("(");
		while(walk2 !=null){
			sb2.append(walk2.getElement());
			if (walk2 != tail)
				sb2.append(", ");
				walk2 = walk2.getNext();
		}
		sb2.append(")");
		return sb.toString()+sb2.toString();
    }*/

	//3.13
	 public void reverse(){
        Node<E> prev = null;
		Node<E> walk = head;
		while(walk != null){
			 Node<E> adv = walk.getNext();
			 walk.setNext(prev);
			 prev = walk;
			 walk = adv;
			 }
		 head = prev;
	 }
	public String concatanator(SinglyLinkedList<E>list2){
		while (!list2.isEmpty()){
			addLast(list2.first());
			list2.removeFirst();
		}
		return toString();
	}
	public String toString() {
	    StringBuilder sb = new StringBuilder("(");
	    Node<E> walk = head;
	    while (walk != null) {
	      sb.append(walk.getElement());
	      if (walk != tail)
	        sb.append(", ");
	      walk = walk.getNext();
	    }
	    sb.append(")");
	    return sb.toString();
	}
}
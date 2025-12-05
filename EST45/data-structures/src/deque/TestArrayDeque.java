package deque;

import utils.Point;

public class TestArrayDeque {

	static ArrayDeque<Point> deque = new ArrayDeque<>();
	//static LinkedDeque<Point> deque = new LinkedDeque<>();
	//static StackDeque<Point> deque = new StackDeque<>();
	//static QueueDeque<Point> deque = new QueueDeque<>();
	
	public static void main(String[] args) {
		System.out.println("Adicionando quatro elementos...");
		deque.addFirst(new Point(1, 8));
		deque.addFirst(new Point(7, -2));
		deque.addFirst(new Point(6, 1));
		deque.addFirst(new Point(0, 10));
		deque.addFirst(new Point(0, 10));
		deque.addFirst(new Point(0, 10));
		deque.addFirst(new Point(0, 10));
		deque.addFirst(new Point(0, 10));


		System.out.println("Deque: " + deque.toString());
		System.out.println("Primeiro elemento: " + deque.first());
		//System.out.println("Último elemento: " + deque.last());
		System.out.println("Removendo + 1 elemento: " + deque.removeLast());
		System.out.println("Removendo + 1 elemento: " + deque.removeFirst());
		
		System.out.println("Adicionando dois elementos...");
		deque.addLast(new Point(4, 4));
		deque.addLast(new Point(-1, 5));

		System.out.println("Deque: " + deque.toString());
		System.out.println("Tamanho: " + deque.size());
		System.out.println("Vazio? " + deque.isEmpty());
	}
}

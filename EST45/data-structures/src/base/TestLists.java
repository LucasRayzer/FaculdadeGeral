package base;

import utils.Point;

public class TestLists {
	
	static DoublyLinkedList<Point> list = new DoublyLinkedList<>();
    static DoublyLinkedList<Point> list2 = new DoublyLinkedList<>();
    //static CircularlyLinkedList<Point> list = new CircularlyLinkedList<>();
    //static CircularlyLinkedList<Point> list2 = new CircularlyLinkedList<>();
    //static SinglyLinkedList<Point> list = new SinglyLinkedList<>();
    //static SinglyLinkedList<Point> list2 = new SinglyLinkedList<>();
    
	public static void main(String[] args) {
		System.out.println("Adicionando elementos...");
        list.addFirst(new Point(2, 4));
        list.addFirst(new Point(7, 0));
        list.addFirst(new Point(-1, 6));
        list.addLast(new Point(3, 5));
        list.addLast(new Point(7, 9));

        list2.addFirst(new Point(2, 9));
        list2.addFirst(new Point(2, 0));
        list2.addFirst(new Point(-1, 6));
        list2.addLast(new Point(5, -5));
        list2.addLast(new Point(4, -9));



        System.out.println("Lista atual: " + list.toString());
        System.out.println("Primeiro elemento: " + list.first().toString());
		System.out.println("Último elemento: " + list.last().toString());
		
        System.out.println("Removendo o primeiro elemento...");
        list.removeFirst();
        System.out.println("Removendo o Último Elemento...");
        list.removeLast();
		
        System.out.println("Lista atual: " + list.toString());
		System.out.println("Tamanho da lista: " + list.size());

        System.out.println("Lista atual 2: " + list2.toString());
        System.out.println("Primeiro elemento 2: " + list2.first().toString());
		System.out.println("Último elemento 2: " + list2.last().toString());

        System.out.println("Removendo o primeiro elemento  2  ...");
        list2.removeFirst();

        System.out.println("Removendo o Último Elemento  2  ...");
        list2.removeLast();
		
        System.out.println("Lista atual 2 : " + list2.toString());
		System.out.println("Tamanho da lista 2 : " + list2.size());
        //3.8
        //System.out.println("É igual? " + list.comp(list2) );
        //3.9 e 3.10
        System.out.println(list.concatanator(list2));
        //System.out.println(list.reverse());
        System.out.println(list2.concatanate(list));


    }
}

package list;

import utils.Point;

import java.util.Comparator;

public class TestLinkedList {
	//static List<Point> list = new LinkedList<>();
	static ArrayList<Point> list = new ArrayList<>(new PointComparator());
	//static List<Point> list = new StackList<>();

	public static void main(String[] args) {
		System.out.println("Adicionando quatro elementos na lista...");
		list.add(0, new Point(0, 0));
		list.add(0, new Point(3, -7));
		list.add(2, new Point(8, 5));
		list.add(2, new Point(2, 4));

		System.out.println("Lista: " + list.toString());
		System.out.println("Tamanho: " + list.size());
		System.out.println("Vazia? " + list.isEmpty());
		
		System.out.println("Setando um novo elemento na posição 1: " + list.set(1, new Point(9, 9)));
		System.out.println("Lista: " + list.toString());
		System.out.println("Removendo o elemento da posição 2: " + list.remove(2));
		System.out.println("Lista: " + list.toString());
		System.out.println("Acessando o elemento da posição 1: " + list.get(1));
		System.out.println("Imprimindo no array list "+list.toList());
		//System.out.println(list.clearMen());
		System.out.println(list.toString());
		System.out.println("comparando o 9,9 "+ list.GenericBinarySearch(new Point(9,9)));

		}
	private static class PointComparator implements Comparator<Point> {
		public int compare(Point a, Point b) {
			if(a.getX() == b.getX()) return ((int) a.getY() - (int) b.getY());
			return ((int) a.getX() - (int) b.getX());
		}
	}
}

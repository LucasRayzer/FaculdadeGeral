package stack;

import deque.StackDeque;
import utils.Point;

public class TestStack {
	
	//static ArrayStack<Point> stack = new ArrayStack<>();
	//static ArrayStack<Point> stack2 = new ArrayStack<>();
	//static LinkedStack<Point> stack = new LinkedStack<>();
	//static PriorityStack<Point> stack = new PriorityStack<>();
	static StackDeque<Point> stack = new StackDeque<>();

	public static void main(String[] args) {
		System.out.println("Inserindo elementos na pilha...");
		stack.push(new Point(1, -1));
		stack.push(new Point(0, 6));
		stack.push(new Point(9, 5));
		stack.push(new Point(-3, 8));

		System.out.println("Pilha: " + stack.toString());
		System.out.println("Removendo um elemento: " + stack.pop().toString());
		System.out.println("Removendo outro elemento: " + stack.top().toString());
		System.out.println("Pilha: " + stack.toString());
		System.out.println("Tamanho: " + stack.size());
		System.out.println("Vazia? " + stack.isEmpty());
		//4.4
		//importante comenttar o elemento que é removido para não haver confusão
		//static <E> void transfer(Stack<E> stack, Stack<E> stack2){
		//	while(!stack.isEmpty())
		//		stack2.push(stack.pop());
		//}
		//System.out.println("Transferindo..."+ stack.transfer(stack,stack2));
		//System.out.println(stack2.toString());
		//System.out.println(stack.toString());
		//4.5
		//System.out.println("Removendo tudo da pilha" + stack.remove(stack));
		System.out.println("Vazia? " + stack.isEmpty());
		System.out.println();

		System.out.println("Removendo três elementos...");
		stack.pop();
		stack.pop();
		stack.pop();

		System.out.println("Vazia? " + stack.isEmpty());
		System.out.println();


	}
}

package stack;

public class ArrayStack<E> implements Stack<E> {
	public static final int CAPACITY = 3;
	private E[] data;
	private int t = -1;

	public ArrayStack() { this(CAPACITY); }

	public ArrayStack(int capacity) {
		data = (E[]) new Object[capacity];
	}

	public int size() { return (t + 1); }
	public boolean isEmpty() { return (t == -1); }
	//5.10
	public void resize (int capacity) {

			E[] temp = (E[]) new Object[capacity];
			for(int k = 0; k <size();k++){
				temp[k] = data[k];
			}
			data = temp;
	}
	public void push(E e) {

		if (size() == data.length)
			resize(2 * data.length); // Alteração 5.10
		data[++t] = e;
	}

	public E top() {
		if (isEmpty()) return null;
		return data[t];
	}
	//4.4
	public Stack <E> transfer(ArrayStack<E> stack, ArrayStack<E> stack2) {

			while (!stack.isEmpty()) {
				stack2.push(stack.pop());
			}
			return stack2;

	}
	//4.5_2
	public Stack<E> remove (ArrayStack<E> stack){
		while(!stack.isEmpty()){
			stack.pop();

		}
		return stack;
	}
	public E pop() {
		if (isEmpty()) return null;
		E answer = data[t];
		data[t] = null;
		t--;
		return answer;
	}
	/*
	public Stack <E> transfer(ArrayStack<E> stack, ArrayStack<E> stack2){

		while (!stack.isEmpty()){
			stack2.push(stack.pop());
		}
		return stack2;

	}
	*/

	//4.5
	/*
	public Stack<E> eliminate(ArrayStack<E> stack){

		while(!stack.isEmpty()){
			stack.pop();
		}
		return stack;
	}
	*/
	public String toString() {
		StringBuilder sb = new StringBuilder("(");
		for (int j = t; j >= 0; j--) {
			sb.append(data[j]);
			if (j > 0) sb.append(", ");
		}
		sb.append(")");
		return sb.toString();
	}
}

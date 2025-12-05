package list;


import search.sequential.GenericSequentialSearch;

import java.util.Comparator;

public class ArrayList<E> implements List<E> {
	public static final int CAPACITY=16;
	private E[] data;
	private int size = 0;
	
	public ArrayList() { this(CAPACITY);
		this.comp = (new DefaultComparator<E>());
	}

	public ArrayList(Comparator<E> c) {this(CAPACITY);
		comp = c;
	}
	
	public ArrayList(int capacity) {data = (E[]) new Object[capacity];
	}
	
	public int size() { return size; }
	public boolean isEmpty() { return size == 0; }


	//5.7
	public void resizeForFour (int capacity) {
	 resize(size () + size/4);
	}

	//5.8
	//é de n elementos também, como fazemos de novo, é O(n²)


	public E get(int i) {
		checkIndex(i, size);
		return data[i];
	}
	
	public E set(int i, E e) {
		checkIndex(i, size);
		E temp = data[i];
		data[i] = e;
		return temp;
	}
	
	public void add(int i, E e) {
		checkIndex(i, size + 1);
		if (size == data.length)
			resize(2 * data.length);
		for (int k=size-1; k >= i; k--)
			data[k+1] = data[k];
		data[i] = e;
		size++;
	}
	//5.9
	 public void add2(int i, E e) {
		 checkIndex(i, size + 1);
		 if (size == data.length) {
			 E[] temp = (E[]) new Object[2 * data.length];
			 for (int k = 0; k < i; k++)
				 temp[k] = data[k];
			 temp[i] = e;
			 for (int k = i + 1; k < size + 1; k++)
				 temp[k] = data[k + 1];
			 data = temp;
		 } else {
			 for (int k = size - 1; k >= i; k--)
				 data[k + 1] = data[k];
			 data[i] = e;
		 }
		 size++;
	 }
	public void add(E e) {
		add(size, e);
	}

	//5.11
	public boolean contains (Object o){
		for (int i = 0; i<size();i++){
			if (this.data[i].equals(o)) {
			return true;
			}
		}
	return false;
	}
	//5.12
	public void removeAll(E e){
		for(int i =0; i< size();i++){
			data[i] =null;
		}
		size=0;
	}
	public E remove(int i) {
		checkIndex(i, size);
		E temp = data[i];
		for (int k=i; k < size-1; k++)
			data[k] = data[k+1];
		data[size-1] = null;
		size--;
		return temp;
	}
	//5.6
	public void trimToSize(){
		int capacity = size;
		resize(capacity);
	}

	//5.3
	public LinkedList<E> tolinked (List list){
		LinkedList<E> tranfer = new LinkedList<>();
		for (int i = 0 ; i<size(); i++){
			tranfer.add(i,this.get(i));
		}
		return tranfer;
	}
	@Override
	public String toArray() {
		return null;
	}
	/*
	@Override
	public LinkedList toList(E e) {
		return null;
	}*/

	@Override
	public ArrayList<E> toarray() {
		return null;
	}



	public LinkedList<E> toList() {
		LinkedList<E> toLinked = new LinkedList<>();
		for(int i = 0; i<size; i++){
			toLinked.add(i,get(i));
		}
		return toLinked;
	}

	protected void checkIndex(int i, int n) {
		if (i < 0 || i >= n)
			throw new IndexOutOfBoundsException("Illegal index: " + i);
	}
	
	protected void resize(int capacity) {
		E[] temp = (E[]) new Object[capacity];
		for (int k=0; k < size; k++)
			temp[k] = data[k];
		data = temp;
	}
	
	public String toString() {
		StringBuilder sb = new StringBuilder("(");
		for (int j = 0; j < size; j++) {
			if (j > 0) sb.append(", ");
			sb.append(data[j]);
		}
		sb.append(")");
		return sb.toString();
	}
	public void trimtosize(){
		int aux = size();
		resize(aux);
	}
	public boolean clearMen(){
		for(int i = 0; i<size;i++){
			data[i] = null;
		}
			size=0;
		if(isEmpty()){
			return true;
		}
		return false;
	}
	Comparator<E> comp;

	public int GenericSequentialSearch(E e){
		int aux = -1;
		for(int i = 0; i < size(); i++) {
			if(comp.compare(data[i], e) == 0) {
				aux = i;
			}
			//if(comp.compare(data[i], e) < 0)
			//	return -1;
		}

		return aux;
	}
	public int GenericBinarySearch(E e){
		int start = 0;
		int end = size()-1;
		int mid;

		do {
			mid = (start + end)/2;
			if(comp.compare(data[mid], e) < 0)
				start = mid + 1;
			else
				end = mid - 1;

		}while (comp.compare(data[mid], e)!= 0 && start <= end);
			if(comp.compare(data[mid], e) == 0)
				return mid;
			else
				return -1;

	}
	}

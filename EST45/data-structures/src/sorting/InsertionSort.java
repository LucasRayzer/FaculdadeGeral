package sorting;

import java.util.Comparator;

import list.List;

public class InsertionSort<E> {
    Comparator<E> comp;
	
	public InsertionSort() {
		this(new DefaultComparator<E>());
	}
	
	public InsertionSort(Comparator<E> c) {
		comp = c;
	}
   
    public void insertionSort(E[] array) {
        for (int i = 1; i < array.length; i++)
            insertInOrder(array[i], array, 0, i - 1);
    }

    private void insertInOrder(E element, E[] array, int begin, int end) {
        int index = end;  
        while ((index >= begin) && (comp.compare(element, array[index]) < 0)) {
            array[index + 1] = array[index];
            index--;
        }
        array[index + 1] = element;
    }

    public void bubbleSort(E[]array) {
        for (int i = array.length-1; i > 0 ; i--) {
            for (int j = 0; j < i; j++) {
                if(comp.compare(array[i],array[j]) < 0){
                    E temp= array[j];
                    array[j] = array[i];
                    array[i] = temp;
                }
            }
        }

    }

    public void insertionSort(List<E> list) {
        for (int i = 1; i < list.size(); i++)
            insertInOrder(list.get(i), list, 0, i - 1);
    }

    private void insertInOrder(E element, List<E> list, int begin, int end) {
        int index = end;  
        while ((index >= begin) && (comp.compare(element, list.get(index)) < 0)) {
            list.set(index + 1, list.get(index));
            index--;
        }
        list.set(index + 1, element);
    }


    public boolean itSorted(E[]array) {
        boolean sexo = true;
        for (int i = 0 ; i< array.length-1 ; i ++){
            if (sexo && comp.compare(array[i], array[i+1])>0){
                sexo = false;
            }
        }
        return sexo;
    }




}
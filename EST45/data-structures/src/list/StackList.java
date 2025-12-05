package list;

public class StackList<E> implements List<E>{

    private ArrayList<E> StackList = new ArrayList<>();

    @Override
    public int size() {
        return StackList.size();
    }

    @Override
    public boolean isEmpty() {
        return StackList.isEmpty();
    }

    @Override
    public E get(int i) {
        return StackList.get(i);
    }

    @Override
    public E set(int i, E e) {
        return StackList.set(i,e);
    }

    @Override
    public void add(int i, E e) {
    StackList.add(i,e);
    }

    @Override
    public E remove(int i) {
        return StackList.remove(i);
    }
    public String  toString(){
        return StackList.toString();
    }
    public String toArray (){
        return null;
    }

    @Override
    public LinkedList<E> toList() {
        return null;
    }

    @Override
    public ArrayList toarray() {
        return null;
    }
    public boolean clearMen(){
    return false;
    }

    @Override
    public int GenericSequentialSearch(E e) {
        return 0;
    }
}

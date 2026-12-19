import java.util.List;

public class ArrayDeque61B<T> implements Deque61B<T> {

    private T[] arr;
    private int first;
    private int last;
    private int size;
    private int length;
    private int firstStep;
    private int lastStep;

    //  How to make the AList circular?
    //
    public ArrayDeque61B() {
        this.arr = (T[]) new Object[8];

        first = 0;
        last = 1;
        size = 0;
        length = 8;
        firstStep = 0;
        lastStep = 0;
    }

    private void expand() {
        int newLen = length * 2;
        T[] newArr = (T[]) new Object[newLen];
        int newFirst = (-firstStep + newLen) % newLen;

        // 按first逆序重建
        for (int i = 0; i < size; i++) {
            newArr[(newFirst + 1 + i) % newLen] = arr[(first + 1 + i) % length];
        }

        arr = newArr;
        length = newLen;
        first = newFirst;
        last = lastStep % newLen;
    }


    /**
     * Add {@code x} to the front of the deque. Assumes {@code x} is never null.
     *
     * @param x item to add
     */
    @Override
    public void addFirst(T x) {
        if (size < length) {
            arr[first] = x;
            first = (first -1 + length) % length;
            size++;
            firstStep++;
        } else {    // first == last - 1
            expand();
            addFirst(x);
        }
    }

    /**
     * Add {@code x} to the back of the deque. Assumes {@code x} is never null.
     *
     * @param x item to add
     */
    @Override
    public void addLast(T x) {

    }

    /**
     * Returns a List copy of the deque. Does not alter the deque.
     *
     * @return a new list copy of the deque.
     */
    @Override
    public List<T> toList() {
        return List.of();
    }

    /**
     * Returns if the deque is empty. Does not alter the deque.
     *
     * @return {@code true} if the deque has no elements, {@code false} otherwise.
     */
    @Override
    public boolean isEmpty() {
        return false;
    }

    /**
     * Returns the size of the deque. Does not alter the deque.
     *
     * @return the number of items in the deque.
     */
    @Override
    public int size() {
        return 0;
    }

    /**
     * Return the element at the front of the deque, if it exists.
     *
     * @return element, otherwise {@code null}.
     */
    @Override
    public T getFirst() {
        return null;
    }

    /**
     * Return the element at the back of the deque, if it exists.
     *
     * @return element, otherwise {@code null}.
     */
    @Override
    public T getLast() {
        return null;
    }

    /**
     * Remove and return the element at the front of the deque, if it exists.
     *
     * @return removed element, otherwise {@code null}.
     */
    @Override
    public T removeFirst() {
        return null;
    }

    /**
     * Remove and return the element at the back of the deque, if it exists.
     *
     * @return removed element, otherwise {@code null}.
     */
    @Override
    public T removeLast() {
        return null;
    }

    /**
     * The Deque61B abstract data type does not typically have a get method,
     * but we've included this extra operation to provide you with some
     * extra programming practice. Gets the element, iteratively. Returns
     * null if index is out of bounds. Does not alter the deque.
     *
     * @param index index to get
     * @return element at {@code index} in the deque
     */
    @Override
    public T get(int index) {
        return null;
    }

    /**
     * This method technically shouldn't be in the interface, but it's here
     * to make testing nice. Gets an element, recursively. Returns null if
     * index is out of bounds. Does not alter the deque.
     *
     * @param index index to get
     * @return element at {@code index} in the deque
     */
    @Override
    public T getRecursive(int index) {
        return null;
    }

    public static void main(String[] args) {
        ArrayDeque61B<Integer> myAList = new ArrayDeque61B();
        for (int i = 0; i < 11; i++) {
            myAList.addFirst(1);
        }
        myAList.expand();
    }
}

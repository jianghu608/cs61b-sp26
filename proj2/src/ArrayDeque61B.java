import java.util.ArrayList;
import java.util.List;

public class ArrayDeque61B<T> implements Deque61B<T> {

    private T[] arr;
    private int nextFirst;
    private int nextLast;
    private int size;
    private int capacity;


    //  How to make the AList circular?
    //
    public ArrayDeque61B() {
        this.arr = (T[]) new Object[8];

        nextFirst = 0;
        nextLast = 1;
        size = 0;
        capacity = 8;
    }

    private void expand() {
        T[] newArr = (T[]) new Object[capacity * 2];

        // 按first逆序重建
        for (int i = 0; i < size; i++) {
            newArr[i] = arr[(nextFirst + 1 + i + capacity) % capacity];
        }

        arr = newArr;
        capacity = capacity * 2;
        nextFirst = capacity - 1;
        nextLast = size;
    }

    public int testResizeHelper() {
        return capacity;
    }

    private void shrink() {
        T[] newArr = (T[]) new Object[capacity / 2];

        for (int i = 0; i < size; i++) {
            newArr[i] = arr[(nextFirst + 1 + i + capacity) % capacity];
        }

        arr = newArr;
        capacity = capacity / 2;
        nextFirst = capacity - 1;
        nextLast = size;
    }


    /**
     * Add {@code x} to the front of the deque. Assumes {@code x} is never null.
     *
     * @param x item to add
     */
    @Override
    public void addFirst(T x) {
        if (size == capacity) {
            expand();
        }

        arr[nextFirst] = x;
        nextFirst = (nextFirst - 1 + capacity) % capacity;
        size++;
    }

    /**
     * Add {@code x} to the back of the deque. Assumes {@code x} is never null.
     *
     * @param x item to add
     */
    @Override
    public void addLast(T x) {
        if (size == capacity) {
            expand();
        }

        arr[nextLast] = x;
        nextLast = (nextLast + 1 + capacity) % capacity;
        size++;
    }

    /**
     * Returns a List copy of the deque. Does not alter the deque.
     *
     * @return a new list copy of the deque.
     */
    @Override
    public List<T> toList() {
        ArrayList<T> returnList = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            returnList.add(arr[(nextFirst + 1 + i + capacity) % capacity]);
        }
        return returnList;
    }

    /**
     * Returns if the deque is empty. Does not alter the deque.
     *
     * @return {@code true} if the deque has no elements, {@code false} otherwise.
     */
    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Returns the size of the deque. Does not alter the deque.
     *
     * @return the number of items in the deque.
     */
    @Override
    public int size() {
        return size;
    }

    /**
     * Return the element at the front of the deque, if it exists.
     *
     * @return element, otherwise {@code null}.
     */
    @Override
    public T getFirst() {
        return arr[(nextFirst + 1 + capacity) % capacity];
    }

    /**
     * Return the element at the back of the deque, if it exists.
     *
     * @return element, otherwise {@code null}.
     */
    @Override
    public T getLast() {
        return arr[(nextLast - 1 + capacity) % capacity];
    }

    /**
     * Remove and return the element at the front of the deque, if it exists.
     *
     * @return removed element, otherwise {@code null}.
     */
    @Override
    public T removeFirst() {
        T oldFirst = getFirst();

        if (!isEmpty()) {
            arr[(nextFirst + 1 + capacity) % capacity] = null;
            nextFirst = (nextFirst + 1 + capacity) % capacity;
            size--;
        }

        if (capacity > 32 && size * 4 < capacity) {
            shrink();
        }

        return oldFirst;
    }

    /**
     * Remove and return the element at the back of the deque, if it exists.
     *
     * @return removed element, otherwise {@code null}.
     */
    @Override
    public T removeLast() {
        T oldLast = getLast();

        if (!isEmpty()) {
            arr[(nextLast - 1 + capacity) % capacity] = null;
            nextLast = (nextLast - 1 + capacity) % capacity;
            size--;
        }

        if (capacity > 32 && size * 4 < capacity) {
            shrink();
        }

        return oldLast;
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
        if (index <= size - 1 && index >= -size) {
            if (index >= 0) {
                return arr[(nextFirst + 1 + index + capacity) % capacity];
            }
            if (index < 0) {
                return arr[(nextLast + index + capacity) % capacity];
            }
        }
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
        return get(index);
    }

    public static void main(String[] args) {
        ArrayDeque61B<Integer> myAList = new ArrayDeque61B<>();
        for (int i = 0; i < 20; i++) {
            myAList.addFirst(i);
        }
    }
}

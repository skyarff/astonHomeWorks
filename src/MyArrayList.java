public class MyArrayList<E> {

    private static final int DEFAULT_CAPACITY = 16;
    private int size;

    private Object[] elementData;

    public MyArrayList() {
        this.elementData = new Object[DEFAULT_CAPACITY];
        this.size = 0;
    }

    public MyArrayList(int initialCapacity) {
        if (initialCapacity > 0) {
            this.elementData = new Object[initialCapacity];
        } else if (initialCapacity == 0) {
            this.elementData = new Object[]{};
        } else {
            throw new IllegalArgumentException("Illegal Capacity: " + initialCapacity);
        }
        this.size = 0;
    }

    public int size() {
        return size;
    }

    private void ensureCapacity(int minCapacity) {
        int oldCapacity = elementData.length;
        if (minCapacity > oldCapacity) {
            int newCapacity = minCapacity * 2;

            Object[] newElementData = new Object[newCapacity];
            for (int i = 0; i < size; i++) {
                newElementData[i] = elementData[i];
            }
            elementData = newElementData;
        }
    }

    public void add(E e) {
        ensureCapacity(size + 1);
        elementData[size++] = e;
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Индекс: " + index + " , Размер: " + size);
        }
    }

    public E get(int index) {
        checkIndex(index);
        return (E)elementData[index];
    }


    public E remove(int index) {
        checkIndex(index);

        E oldValue = (E)elementData[index];

        int numToMove = size - (index + 1);

        if (numToMove > 0) {

            for (int i = 0; i < numToMove; i++) {
                elementData[index + i] = elementData[index + i + 1];
            }
        }

        elementData[--size] = null;
        return oldValue;
    }


    public boolean addAll(MyArrayList<? extends E> c) {
        int numNew = c.size();
        if (numNew == 0) {
            return false;
        }

        ensureCapacity(size + numNew);
        for (int i = 0; i < numNew; i++) {
            this.elementData[size + i] = c.elementData[i];
        }

        size += numNew;
        return true;
    }
}
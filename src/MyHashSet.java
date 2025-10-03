public class MyHashSet<E> {

    private static class Node<E> {
        final int hash;
        final E value;
        Node<E> next;

        Node(int hash, E value, Node<E> next) {
            this.hash = hash;
            this.value = value;
            this.next = next;
        }
    }

    private static final int DEFAULT_CAPACITY = 16;
    private static final float DEFAULT_LOAD_FACTOR = 0.5f;


    private Node<E>[] table;

    private int size;
    private int threshold;

    public MyHashSet() {
        this.table = new Node[DEFAULT_CAPACITY];
        this.threshold = (int) (DEFAULT_CAPACITY * DEFAULT_LOAD_FACTOR);
        this.size = 0;
    }

    private int hash(Object key) {
        return (key == null) ? 0 : key.hashCode();
    }

    private int getIndex(int hash) {
        return hash & (table.length - 1); // маска, которая отбрасывает старшие биты, аналогия для % -1
    }

    public boolean add(E element) {
        int elementHash = hash(element);
        int index = getIndex(elementHash);

        Node<E> currentNode = table[index];
        while (currentNode != null) {
            // Сравниваем по хэшу и по equals()
            if (currentNode.hash == elementHash &&
                    (element == null ? currentNode.value == null : element.equals(currentNode.value))) {
                return false;
            }
            currentNode = currentNode.next;
        }

        Node<E> newNode = new Node<>(elementHash, element, table[index]);
        table[index] = newNode;
        size++;

        if (size > threshold) {
            resize();
        }

        return true;
    }

    public boolean remove(E element) {
        int elementHash = hash(element);
        int index = getIndex(elementHash);

        Node<E> currentNode = table[index];
        Node<E> prevNode = null;

        while (currentNode != null) {
            if (currentNode.hash == elementHash &&
                    (element == null ? currentNode.value == null : element.equals(currentNode.value))) {

                if (prevNode == null) {
                    table[index] = currentNode.next;
                } else {
                    prevNode.next = currentNode.next;
                }
                size--;
                return true;
            }
            prevNode = currentNode;
            currentNode = currentNode.next;
        }

        return false;
    }


    private void resize() {
        int oldCapacity = table.length;
        int newCapacity = oldCapacity * 2;

        Node<E>[] newTable = new Node[newCapacity];
        for (int i = 0; i < oldCapacity; i++) {
            Node<E> node = table[i];
            while (node != null) {
                Node<E> nextNode = node.next;

                int newIndex = node.hash & (newCapacity - 1);

                node.next = newTable[newIndex];
                newTable[newIndex] = node;

                node = nextNode;
            }
        }

        table = newTable;
        threshold = (int) (newCapacity * DEFAULT_LOAD_FACTOR);
    }

    public int size() {
        return size;
    }
}
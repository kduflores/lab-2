package Etapa3;

public class StaticList<E> implements Lista<E> {
    private Object[] elements;
    private int size;

    public StaticList(int maxSize) {
        elements = new Object[maxSize];
        size = 0;
    }

    @Override
    public void insert(E element, int index) {
        if (isFull()) {
            throw new RuntimeException("Lista cheia");
        }
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException();
        }
        for (int i = size; i > index; i--) {
            elements[i] = elements[i - 1];
        }
        elements[index] = element;
        size++;
    }

    @Override
    public int contaElementos(E el) {
        return contaElementosRecursivo(el, 0);
    }

    private int contaElementosRecursivo(E el, int index) {
        if (index >= size) {
            return 0;
        }
        int count = 0;
        if (elements[index].equals(el)) {
            count = 1;
        }
        return count + contaElementosRecursivo(el, index + 1);
    }

    @Override
    public int numElements() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public boolean isFull() {
        return size == elements.length;
    }

    @SuppressWarnings("unchecked")
    @Override
    public E get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }
        return (E) elements[index];
    }

    @SuppressWarnings("unchecked")
    @Override
    public E remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }
        E removed = (E) elements[index];
        for (int i = index; i < size - 1; i++) {
            elements[i] = elements[i + 1];
        }
        elements[size - 1] = null;
        size--;
        return removed;
    }
}

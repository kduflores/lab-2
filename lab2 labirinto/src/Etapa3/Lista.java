package Etapa3;

public interface Lista<E> {
    void insert(E element, int index);
    int contaElementos(E el);
    int numElements();
    boolean isEmpty();
    boolean isFull();
    E get(int index);
    E remove(int index);
}

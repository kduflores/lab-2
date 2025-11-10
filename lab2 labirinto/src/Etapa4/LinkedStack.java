package Etapa4;

public class LinkedStack<E> implements Stack<E> {
    private Node<E> top;
    private int count;

    public LinkedStack() {
        top = null;
        count = 0;
    }

    @Override
    public void push(E element) {
        Node<E> newNode = new Node<>(element, top);
        top = newNode;
        count++;
    }

    @Override
    public E pop() {
        if (isEmpty()) {
            throw new UnderflowException();
        }
        E data = top.getElement();
        top = top.getNext();
        count--;
        return data;
    }

    @Override
    public boolean isEmpty() {
        return top == null;
    }

    public boolean isFull() {
        return false; // Lista encadeada não é cheia
    }

    public E top() {
        if (isEmpty()) {
            throw new UnderflowException();
        }
        return top.getElement();
    }

    public int numElements() {
        return count;
    }
}

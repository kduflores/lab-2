package Etapa4;

public class LinkedQueue<E> implements Queue<E> {
    private Node<E> front;
    private Node<E> back;
    private int count;

    public LinkedQueue() {
        front = null;
        back = null;
        count = 0;
    }

    @Override
    public void enqueue(E element) {
        Node<E> newNode = new Node<>(element, null);
        if (isEmpty()) {
            front = newNode;
            back = newNode;
        } else {
            back.setNext(newNode);
            back = newNode;
        }
        count++;
    }

    @Override
    public E dequeue() {
        if (isEmpty()) {
            throw new UnderflowException();
        }
        E data = front.getElement();
        front = front.getNext();
        if (front == null) {
            back = null;
        }
        count--;
        return data;
    }

    @Override
    public boolean isEmpty() {
        return front == null;
    }

    public boolean isFull() {
        return false;
    }

    public E front() {
        if (isEmpty()) {
            throw new UnderflowException();
        }
        return front.getElement();
    }

    public E back() {
        if (isEmpty()) {
            throw new UnderflowException();
        }
        return back.getElement();
    }

    public int numElements() {
        return count;
    }

    // Adiciona método first()
    public E first() {
        return front();
    }
}

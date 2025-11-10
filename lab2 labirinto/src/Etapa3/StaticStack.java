package Etapa3;

public class StaticStack<E> implements Stack<E> {
    private int top;
    private Object[] elements;

    public StaticStack(int maxSize) {
        elements = new Object[maxSize];
        top = -1;
    }

    @Override
    public boolean isEmpty() {
        return top == -1;
    }

    @Override
    public boolean isFull() {
        return top == elements.length - 1;
    }

    @Override
    public int numElements() {
        return top + 1;
    }

    @Override
    public void push(E element) {
        if (isFull()) throw new RuntimeException("Stack overflow");
        elements[++top] = element;
    }

    @Override
    public E pop() {
        if (isEmpty()) throw new RuntimeException("Stack underflow");
        return (E) elements[top--];
    }

    @Override
    public E top() {
        if (isEmpty()) throw new RuntimeException("Stack underflow");
        return (E) elements[top];
    }
}

package myStack;

public class CustomStack {

    private int numberOfElement;
    private String[] elements;

    public CustomStack(int stackSize) {

        elements = new String[stackSize];
    }

    public boolean isEmpty() {

        return numberOfElement == 0;
    }

    public void push(String element) {
        if(numberOfElement == elements.length) {
            throw new IllegalStateException("Stack is full");
        }
        elements[numberOfElement] = element;
        numberOfElement++;
    }
    public String pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Cannot Pop From An Empty Stack");
        }
        return elements[--numberOfElement];
    }

    public int size() {
        return numberOfElement;
    }
    public void peek(String element) {
        if (numberOfElement == elements.length) {
            throw new IllegalStateException("Stack is size is false");
        }
        elements[numberOfElement] = element;
        numberOfElement++;
    }
}

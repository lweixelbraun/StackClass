/**
 * A generic Stack implementation using a Last-In-First-Out (LIFO) principle.
 * Uses a fixed-size array for storage.
 * * @param <T> The type of elements held in this stack.
 */
public class Stack<T> {
    private Object[] elements;
    private int top;
    /**
     * Default constructor: initializes the stack with a capacity of 10.
     */
    public Stack() {
        this.elements = new Object[10];
        this.top = -1;
    }
    /**
     * Parameterized constructor: initializes the stack with a specific size.
     * @param size The maximum capacity of the stack.
     */
    public Stack(int size) {
        this.elements = new Object[size];
        this.top = -1;
    }
    /**
     * Pushes an item onto the top of the stack.
     * @param item The element to be added.
     * @throws StackFullException if the internal array is at capacity.
     */
    public void push(T item) throws StackFullException {
        if (top == elements.length - 1) {
            throw new StackFullException("Stack is full. Cannot push: " + item);
        }
        elements[++top] = item;
    }
    /**
     * Removes and returns the object at the top of the stack.
     * @return The element at the top.
     * @throws StackEmptyException if the stack contains no elements.
     */
    @SuppressWarnings("unchecked")
    public T pop() throws StackEmptyException {
        if (top == -1) {
            throw new StackEmptyException("Stack is empty. Cannot pop.");
        }
        T item = (T) elements[top];
        elements[top--] = null; // Clear reference for GC
        return item;
    }
    /**
     * Looks at the object at the top of the stack without removing it.
     * @return The element at the top.
     * @throws StackEmptyException if the stack contains no elements.
     */
    @SuppressWarnings("unchecked")
    public T peek() throws StackEmptyException {
        if (top == -1) {
            throw new StackEmptyException("Stack is empty. Cannot peek.");
        }
        return (T) elements[top];
    }
    /**
     * Concatenates all elements into a semicolon-separated string.
     * @return A string representation of the stack contents.
     */
    public String list() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i <= top; i++) {
            sb.append(elements[i]);
            if (i < top) {
                sb.append(";");
            }
        }
        return sb.toString();
    }
}

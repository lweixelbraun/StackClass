public class StackTest {
    public static void main(String[] args) {

        // --- Scenario 1: Number Stack (Integer) ---
        System.out.println("--- Testing Integer Stack ---");
        Stack<Integer> numStack = new Stack<>(3); // Small size to test FullException

        try {
            numStack.push(10);
            numStack.push(20);
            numStack.push(30);
            System.out.println("Stack content: " + numStack.list()); // 10;20;30

            // Testing Peek
            System.out.println("Peek top: " + numStack.peek());

            // Testing StackFullException
            numStack.push(40);
        } catch (StackFullException | StackEmptyException e) {
            System.out.println("Caught expected error: " + e.getMessage());
        }

        try {
            // Testing Pop
            System.out.println("Popped: " + numStack.pop()); // Removes 30
            System.out.println("Stack after pop: " + numStack.list());
        } catch (StackEmptyException e) {
            System.out.println(e.getMessage());
        }

        System.out.println();

        // --- Scenario 2: Text Stack (String) ---
        System.out.println("--- Testing String Stack ---");
        Stack<String> textStack = new Stack<>(); // Default size 10

        try {
            textStack.push("Hello");
            textStack.push("World");
            textStack.push("Generics");

            System.out.println("Current list: " + textStack.list());

            // Emptying the stack to test StackEmptyException
            textStack.pop(); // Generics
            textStack.pop(); // World
            textStack.pop(); // Hello

            System.out.println("Stack emptied. Attempting one more pop...");
            textStack.pop(); // This should trigger the exception

        } catch (StackFullException | StackEmptyException e) {
            System.out.println("Caught expected error: " + e.getMessage());
        }
    }
}

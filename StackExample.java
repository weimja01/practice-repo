import java.util.Stack;

public class StackExample {
    public static void main(String[] args) {
        // Create a new Stack of Strings
        Stack<String> fruits = new Stack<>();

        // 1. Push elements onto the stack
        System.out.println("Pushing elements onto the stack:");
        fruits.push("Apple");
        fruits.push("Banana");
        fruits.push("Cherry");
        System.out.println("Stack after pushes: " + fruits); // Output: [Apple, Banana, Cherry]

        // 2. Peek at the top element (without removing it)
        String topFruit = fruits.peek();
        System.out.println("\nTop element (peek): " + topFruit); // Output: Cherry
        System.out.println("Stack after peek: " + fruits); // Output: [Apple, Banana, Cherry]

        // 3. Pop elements from the stack
        System.out.println("\nPopping elements from the stack:");
        String poppedFruit1 = fruits.pop();
        System.out.println("Popped element: " + poppedFruit1); // Output: Cherry
        System.out.println("Stack after first pop: " + fruits); // Output: [Apple, Banana]

        String poppedFruit2 = fruits.pop();
        System.out.println("Popped element: " + poppedFruit2); // Output: Banana
        System.out.println("Stack after second pop: " + fruits); // Output: [Apple]

        // 4. Check if the stack is empty
        boolean isEmpty = fruits.empty();
        System.out.println("\nIs the stack empty? " + isEmpty); // Output: false

        // 5. Pop the last remaining element
        fruits.pop();
        System.out.println("Stack after final pop: " + fruits); // Output: []

        // 6. Check if the stack is empty again
        isEmpty = fruits.empty();
        System.out.println("Is the stack empty now? " + isEmpty); // Output: true
    }
}
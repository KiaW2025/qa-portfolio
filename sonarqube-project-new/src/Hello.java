public class Hello {
    public static void main(String[] args) {
        String message = "Hello World!";
        System.out.println(message);

        // This is a code smell - unused variable
        String unusedVariable = "I am not used";

        // Potential bug - division by zero risk
        int a = 10;
        int b = 0;
        int result = a / b; // Will cause runtime error
    }
}

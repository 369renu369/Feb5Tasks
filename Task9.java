public class Task9 {
    public static void main(String[] args) {

        int maxRetries = 3;
        int attempt = 1;
        boolean success = false;

        while (attempt <= maxRetries) {
            System.out.println("API call attempt: " + attempt);

            if (attempt == 2) {
                success = true;
            }

            if (success) {
                System.out.println("API call successful!");
                break; 
            }

            attempt++;
        }

        if (!success) {
            System.out.println("API call failed after 3 attempts.");
        }
    }
}

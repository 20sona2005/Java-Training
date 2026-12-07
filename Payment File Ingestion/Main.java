package Payment File Ingestion;

public class Main {
    public static void main(String[] args) {
        // Example usage of ValidationException
        try {
            throw new ValidationException("Validation failed");
        } catch (ValidationException e) {
            System.out.println("Caught ValidationException: " + e.getMessage());
        }
    }
}

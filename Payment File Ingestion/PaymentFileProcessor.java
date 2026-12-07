
import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

class PaymentException extends Exception {
    PaymentException(String message) {
        super(message);
    }

    PaymentException(String message, Throwable cause) {
        super(message, cause);
    }
}

class ValidationException extends PaymentException {
    ValidationException(String message) {
        super(message);
    }

    ValidationException(String message, Throwable cause) {
        super(message, cause);
    }
}

class ReconciliationException extends PaymentException {
    ReconciliationException(String message) {
        super(message);
    }
}

class InvalidAmountException extends Exception {
    InvalidAmountException(String message) {
        super(message);
    }

    InvalidAmountException(String message, Throwable cause) {
        super(message, cause);
    }
}

class AuditWriter implements AutoCloseable {

    public AuditWriter() {
        System.out.println("Audit Writer Opened");
    }

    public void write(String message) {
        System.out.println("AUDIT: " + message);
    }

    public void close() {
        System.out.println("Audit Writer Closed");
    }
}

public class PaymentFileProcessor {

    public static void main(String[] args) {

        List<String> errors = new ArrayList<>();
        List<String> errorTypes = new ArrayList<>();
        Map<String, Double> payments = new HashMap<>();

        int success = 0;

        try (BufferedReader br = new BufferedReader(
                new FileReader("payments.csv"));
             AuditWriter audit = new AuditWriter()) {

            System.out.println("Processing Payment File");

            String line;
            br.readLine();

            while ((line = br.readLine()) != null) {

                try {
                    String[] data = line.split(",");

                    String paymentId = data[0];
                    String mode = data[1];

                    double amount;

                    try {
                        amount = Double.parseDouble(data[2]);
                    } catch (NumberFormatException e) {
                        throw new InvalidAmountException(
                                "Invalid number format", e);
                    }

                    if (amount <= 0) {
                        throw new InvalidAmountException(
                                "Amount must be greater than zero");
                    }

                    if (amount > 100000) {
                        throw new ReconciliationException(
                                "Amount exceeds settlement limit");
                    }

                    payments.put(mode,
                            payments.getOrDefault(mode, 0.0) + amount);

                    success++;

                } catch (InvalidAmountException e) {

                    errors.add(e.getMessage());
                    errorTypes.add("InvalidAmountException");

                    System.out.println("Invalid Amount: " + e.getMessage());

                    if (e.getCause() != null) {
                        System.out.println("Original Cause: "
                                + e.getCause());
                    }

                } catch (ReconciliationException e) {

                    errors.add(e.getMessage());
                    errorTypes.add("ReconciliationException");

                    System.out.println("Reconciliation Error: "
                            + e.getMessage());

                } catch (PaymentException e) {

                    errors.add(e.getMessage());
                    errorTypes.add("PaymentException");

                }
            }

            audit.write("Payment processing completed");

        } catch (FileNotFoundException e) {

            System.out.println("CSV file not found: " + e.getMessage());

        } catch (IOException e) {

            System.out.println("File error: " + e.getMessage());
        }

        System.out.println("\n===== PAYMENT SUMMARY =====");

        System.out.println("Successful Payments: " + success);
        System.out.println("Failed Payments: " + errors.size());

        System.out.println("\n===== FAILURES PER ERROR TYPE =====");

        Map<String, Long> failureCount =
                errorTypes.stream()
                        .collect(Collectors.groupingBy(
                                e -> e, Collectors.counting()));

        failureCount.forEach((type, count) ->
                System.out.println(type + ": " + count));

        System.out.println("\n===== TOTAL AMOUNT PER PAYMENT MODE =====");

        payments.forEach((mode, amount) ->
                System.out.println(mode + ": " + amount));

        System.out.println("\n===== ERROR SUMMARY REPORT =====");

        try (BufferedWriter writer =
                     new BufferedWriter(
                             new FileWriter("error_report.txt"))) {

            writer.write("PAYMENT ERROR SUMMARY");
            writer.newLine();

            for (String error : errors) {
                writer.write(error);
                writer.newLine();
            }

            writer.write("\nFAILURES PER ERROR TYPE");

            for (Map.Entry<String, Long> entry : failureCount.entrySet()) {
                writer.newLine();
                writer.write(entry.getKey() + ": " + entry.getValue());
            }

            writer.write("\n\nTOTAL AMOUNT PER PAYMENT MODE");

            for (Map.Entry<String, Double> entry : payments.entrySet()) {
                writer.newLine();
                writer.write(entry.getKey() + ": " + entry.getValue());
            }

            System.out.println("Error report created successfully.");

        } catch (IOException e) {
            System.out.println("Unable to write error report.");
        }
    }
}

package Day_16;

interface PatientCheck {
    String check(double temperature);
}

class Hospital {
    public static void main(String[] args) {

        PatientCheck feverCheck = temperature ->
            temperature > 100 ? "High Fever" : "Normal";

        System.out.println("Patient 1: " + feverCheck.check(102.5));

        System.out.println("Patient 2: " + feverCheck.check(98.6));

        System.out.println("Patient 3: " + feverCheck.check(101.2));
    }
}


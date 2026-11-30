package InsurancePolicySystem;


public class HealthPolicy extends Policy {

    private int age;
    private double basePremium;

    public HealthPolicy(int policyNumber, PolicyStatus status, int age, double basePremium) {
        super(policyNumber, status);
        this.age = age;
        this.basePremium = basePremium;
    }

    @Override
    public double calculatePremium() {

        if (age <= 30) {
            return basePremium;
        } 
        else if (age <= 50) {
            return basePremium * 1.5;
        } 
        else {
            return basePremium * 2;
        }
    }
}


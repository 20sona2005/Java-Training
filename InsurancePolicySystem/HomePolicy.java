package InsurancePolicySystem;


public class HomePolicy extends Policy {

    private double propertyValue;

    public HomePolicy(int policyNumber, PolicyStatus status, double propertyValue) {
        super(policyNumber, status);
        this.propertyValue = propertyValue;
    }

    @Override
    public double calculatePremium() {
        return propertyValue * 0.02;
    }
}

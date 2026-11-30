package InsurancePolicySystem;


public class TravelPolicy extends Policy {

    private int travelDays;
    private double premiumPerDay;

    public TravelPolicy(int policyNumber, PolicyStatus status, int travelDays, double premiumPerDay) {
        super(policyNumber, status);
        this.travelDays = travelDays;
        this.premiumPerDay = premiumPerDay;
    }

    @Override
    public double calculatePremium() {
        return travelDays * premiumPerDay;
    }
}


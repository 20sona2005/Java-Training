package InsurancePolicySystem;


public abstract class Policy {

    private int policyNumber;
    private PolicyStatus status;

    public Policy(int policyNumber, PolicyStatus status) {

        this.policyNumber = policyNumber;
        this.status = status;
    }

    public int getPolicyNumber() {
        return policyNumber;
    }

    public PolicyStatus getStatus() {
        return status;
    }

    public void setStatus(PolicyStatus status) {
        this.status = status;
    }

    public abstract double calculatePremium();
}


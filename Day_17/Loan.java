package Day_17;

public class Loan {
 
    private int loanId;
    private String customerName;
    private String loanType;
    private double amount;
    private double interestRate;
    private int duration;
    private String city;
    private String status;
 
    // Constructor
    public Loan(int loanId, String customerName, String loanType,
                double amount, double interestRate,
                int duration, String city, String status) {
 
        this.loanId = loanId;
        this.customerName = customerName;
        this.loanType = loanType;
        this.amount = amount;
        this.interestRate = interestRate;
        this.duration = duration;
        this.city = city;
        this.status = status;
    }
 
    // Getters and Setters
 
    public int getLoanId() {
        return loanId;
    }
 
    public void setLoanId(int loanId) {
        this.loanId = loanId;
    }
 
    public String getCustomerName() {
        return customerName;
    }
 
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }
 
    public String getLoanType() {
        return loanType;
    }
 
    public void setLoanType(String loanType) {
        this.loanType = loanType;
    }
 
    public double getAmount() {
        return amount;
    }
 
    public void setAmount(double amount) {
        this.amount = amount;
    }
 
    public double getInterestRate() {
        return interestRate;
    }
 
    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }
 
    public int getDuration() {
        return duration;
    }
 
    public void setDuration(int duration) {
        this.duration = duration;
    }
 
    public String getCity() {
        return city;
    }
 
    public void setCity(String city) {
        this.city = city;
    }
 
    public String getStatus() {
        return status;
    }
 
    public void setStatus(String status) {
        this.status = status;
    }
 
    // toString()
    @Override
    public String toString() {
        return "Loan [loanId=" + loanId
                + ", customerName=" + customerName
                + ", loanType=" + loanType
                + ", amount=" + amount
                + ", interestRate=" + interestRate
                + ", duration=" + duration
                + ", city=" + city
                + ", status=" + status + "]";
    }
}

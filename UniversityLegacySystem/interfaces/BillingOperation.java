package interfaces;
public interface BillingOperation {
    
    double calculateTuitionOrStipend();
    void processPayment(double amount);
    void applyScholarshipOrGrant(double percentage);
}
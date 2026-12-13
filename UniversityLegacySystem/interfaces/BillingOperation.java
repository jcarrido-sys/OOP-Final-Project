package interfaces;
public interface BillingOperation {
    
    double calculateTuitionOrStipend();
    void assessTuition();
    void processPayment(double amount);
    void applyScholarshipOrGrant(double percentage);
}
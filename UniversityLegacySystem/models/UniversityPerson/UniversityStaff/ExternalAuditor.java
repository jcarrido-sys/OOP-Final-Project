package models.UniversityPerson.UniversityStaff;
import java.util.ArrayList;

import models.UniversityPerson.UniversityPerson;

public class ExternalAuditor extends UniversityPerson {

    protected String organization;
    protected ArrayList<String> auditedCourses = new ArrayList<>();
    protected double flatFeeBalance = 0.0;
    protected double discountRate = 0.0;
    protected double assessedFee = 0.0;

    public ExternalAuditor(String id, String fullName, String organization) {
        super(id, fullName);
        this.organization = organization;
    }

    @Override
    public void registerToSystem() {
        System.out.println("[REG] External Auditor " + fullName + " from " + organization);
    }

    @Override
    public void enrollCourse(String courseCode, int units) {
        auditedCourses.add(courseCode + " [AUDIT]");
        System.out.println("[AUDIT] Added " + courseCode + " to audit list.");
    }

    @Override
    public void dropCourse(String courseCode) {
        auditedCourses.removeIf(c -> c.startsWith(courseCode));
        System.out.println("[AUDIT] Removed " + courseCode);
    }

    @Override
    public double calculateTuitionOrStipend() {
        assessTuition();
        return flatFeeBalance;
    }

    @Override
    public void assessTuition() {
        double grossFee = auditedCourses.size() * 2000.0;
        double newAssessedFee = grossFee - (grossFee * this.discountRate);
        flatFeeBalance += newAssessedFee - assessedFee;
        assessedFee = newAssessedFee;
    }

    @Override
    public void processPayment(double amount) {
        flatFeeBalance -= amount;
        System.out.println("[BILLING] Audit fee paid: PHP " + amount + ". Remaining: PHP " + flatFeeBalance);
    }

    @Override
    public void applyScholarshipOrGrant(double percentage) {
        this.discountRate = percentage;
        System.out.println("[BILLING] Corporate partner discount applied.");
    }

    @Override
    public void issueTranscriptOrRecord() {
        System.out.println("=== CERTIFICATE OF ATTENDANCE (NO CREDIT): " + fullName + " ===");
        System.out.println("Audited Courses: " + auditedCourses);
    }

    @Override
    public void approveClearance() {
        System.out.println("[CLEARANCE] Library/Campus pass " + (flatFeeBalance <= 0 ? "ACTIVE" : "SUSPENDED"));
    }
    public String getOrganization() {
    return organization;
}

}
package models.UniversityPerson.UniversityStaff;
import java.util.ArrayList;

import models.UniversityPerson.UniversityPerson;

public class TeachingAssistant extends UniversityPerson {

    protected String assignedCourse;
    protected ArrayList<String> enrolledCourses = new ArrayList<>();
    protected int units = 0;
    protected double tuitionBalance = 0.0;
    protected double monthlyStipend = 18000.0;
    protected double stipendGrant = 0.0;
    protected double assessedTuition = 0.0;
    protected boolean cleared = false;

    public TeachingAssistant(String id, String fullName, String assignedCourse) {
        super(id, fullName);
        this.assignedCourse = assignedCourse;
    }

    @Override
    public void registerToSystem() {
        System.out.println("[REG] Teaching Assistant " + fullName + " assigned to assist " + assignedCourse);
    }

    @Override
    public void enrollCourse(String courseCode, int u) {
        for (String course : enrolledCourses) {
            if (course.startsWith(courseCode + " (")) {
                System.out.println("[ERROR] Course already enrolled.");
                return;
            }
        }
        if (u <= 0) {
        System.out.println("[ERROR] Units must be greater than zero.");
        return;
        }
        enrolledCourses.add(courseCode + " (" + u + "u)");
        units += u;
        System.out.println("[ENROLL] TA " + fullName + " enrolled in " + courseCode);
    }

    @Override
    public void dropCourse(String courseCode) {
        for (int i = 0; i < enrolledCourses.size(); i++) {
            if (enrolledCourses.get(i).startsWith(courseCode + " (")) {

                String course = enrolledCourses.get(i);

                int start = course.indexOf("(") + 1;
                int end = course.indexOf("u)");

                int u = Integer.parseInt(
                    course.substring(start, end)
                );

                units -= u;
                enrolledCourses.remove(i);

                System.out.println("[DROP] Removed "
                    + courseCode + " from exchange record.");

                return;
            }
        }
        System.out.println("[WARN] Course not found.");
    }

    @Override
    public double calculateTuitionOrStipend() {
        return tuitionBalance;
    }
    @Override
    public void assessTuition() {
        double grossTuition = (units * 2800.0) + 6000.0;

        double newAssessedTuition = grossTuition - monthlyStipend - stipendGrant;
        tuitionBalance += newAssessedTuition - assessedTuition;
        assessedTuition = newAssessedTuition;
    }

    @Override
    public void processPayment(double amount) {
        tuitionBalance -= amount;
        System.out.println("[BILLING] TA Ledger adjusted by PHP " + amount + ". Net Balance: PHP " + tuitionBalance);
    }

    @Override
    public void applyScholarshipOrGrant(double flatGrant) {
        if (flatGrant < 0) {
            System.out.println("[ERROR] Grant amount cannot be negative.");
            return;
        }

        stipendGrant = flatGrant;
        assessTuition();
        System.out.println("[GRANT] Applied flat TA stipend grant of PHP " + flatGrant
                + ". Net balance: PHP " + tuitionBalance);
    }

    @Override
    public void issueTranscriptOrRecord() {
        System.out.println("=== TA RECORD: " + fullName + " (Assisting: " + assignedCourse + ") ===");
        System.out.println("Enrolled: " + enrolledCourses + " | Net Ledger: PHP " + tuitionBalance);
    }

    @Override
    public void approveClearance() {
        if (tuitionBalance <= 0) {
            cleared = true;
            System.out.println("[CLEARANCE] TA " + fullName + " cleared.");
        } else {
            cleared = false;
            System.out.println("[CLEARANCE] HOLD: TA owes PHP " + tuitionBalance);
        }
    }
    public String getAssignedCourse() {
    return assignedCourse;
}

public void setMonthlyStipend(double monthlyStipend) {
    this.monthlyStipend = monthlyStipend;
}
}
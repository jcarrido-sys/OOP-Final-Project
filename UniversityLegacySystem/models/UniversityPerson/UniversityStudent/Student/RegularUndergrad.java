package models.UniversityPerson.UniversityStudent.Student;

import models.UniversityPerson.UniversityStudent.UniversityStudent;

public class RegularUndergrad extends UniversityStudent {

    protected String program;
    protected double discountRate = 0.0;

    public RegularUndergrad(String id, String fullName, String program) {
        super(id, fullName);
        this.program = program;
    }

    @Override
    public void registerToSystem() {
        System.out.println("[REG] Undergrad " + fullName + " (" + id + ") registered under " + program);
    }

    @Override
    public void enrollCourse(String courseCode, int units) {
        for (String course : courses) {
            if (course.startsWith(courseCode + " (")) {
                System.out.println("[ERROR] Course already enrolled.");
                return;
            }
        }

        if (units <= 0) {
        System.out.println("[ERROR] Units must be greater than zero.");
        return;
        }

        if (totalUnits + units > 24) {
            System.out.println("[ERROR] Max unit load (24) exceeded for " + fullName);
            return;
        }

        courses.add(courseCode + " (" + units + "u)");
        totalUnits += units;
        System.out.println("[ENROLL] Added " + courseCode + " to " + fullName);
    }

    @Override
    public void dropCourse(String courseCode) {
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).startsWith(courseCode + " (")) {
                String course = courses.get(i);

                // Extract units from the course String
                int start = course.indexOf("(") + 1;
                int end = course.indexOf("u)");

                int units = Integer.parseInt(
                    course.substring(start, end)
                );

                totalUnits -= units;

                courses.remove(i);

                System.out.println("[DROP] Dropped " + courseCode + " for " + fullName);
                return;
            }
        }
        System.out.println("[WARN] Course not found.");
    }

    @Override
    public double calculateTuitionOrStipend() {
        assessTuition();
        return balance;
    }

    @Override
    public void assessTuition() {
        double ratePerUnit = 1500.0;
        double miscFee = 4500.0;
        double gross = (totalUnits * ratePerUnit) + miscFee;

        double newAssessedTuition = gross - (gross * this.discountRate);
        balance += newAssessedTuition - assessedTuition;
        assessedTuition = newAssessedTuition;
    }

    @Override
    public void processPayment(double amount) {
        if (amount <= 0) {
            System.out.println("[ERROR] Invalid payment amount.");
            return;
        }

        balance -= amount;
        System.out.println("[BILLING] Payment of PHP " + amount + " received. Remaining balance: PHP " + balance);
    }

    @Override
    public void applyScholarshipOrGrant(double percentage) {
        this.discountRate = percentage;
        System.out.println("[GRANT] Applied " + (percentage * 100) + "% discount to " + fullName);
    }

    @Override
    public void issueTranscriptOrRecord() {
        System.out.println("=== OFFICIAL RECORD: " + fullName + " [" + id + "] ===");
        System.out.println("Program: " + program + " | Units: " + totalUnits);
        System.out.println("Courses: " + courses);
        System.out.println("Current Balance: PHP " + balance);
    }

    @Override
    public void approveClearance() {
        if (balance <= 0) {
            cleared = true;
            System.out.println("[CLEARANCE] " + fullName + " is CLEARED for exams.");
        } else {
            cleared = false;
            System.out.println("[CLEARANCE] HOLD: " + fullName + " still owes PHP " + balance);
        }
    }
    public String getProgram() {
    return program;
    }
}

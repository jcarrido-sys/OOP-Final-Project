package models.UniversityPerson.UniversityStudent.Student;

import models.UniversityPerson.UniversityStudent.UniversityStudent;

public class GraduateStudent extends UniversityStudent {

    protected String thesisTopic;
    protected double researchGrant = 0.0;

    public GraduateStudent(String id, String fullName, String thesisTopic) {
        super(id, fullName);
        this.thesisTopic = thesisTopic;
    }

    @Override
    public void registerToSystem() {
        System.out.println("[REG] Grad Student " + fullName + " (" + id + ") | Thesis: " + thesisTopic);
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
        if (totalUnits + units > 12) {
            System.out.println("[ERROR] Grad max unit load (12) exceeded for " + fullName);
            return;
        }

        courses.add(courseCode + " (" + units + "u)");
        totalUnits += units;
        System.out.println("[ENROLL] Added grad course " + courseCode + " to " + fullName);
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
        double ratePerUnit = 2800.0;
        double labAndLibraryFee = 6000.0;
        double gross = (totalUnits * ratePerUnit) + labAndLibraryFee;

        double newAssessedTuition = gross - researchGrant;
        balance += newAssessedTuition - assessedTuition;
        assessedTuition = newAssessedTuition;

        if (balance < 0) balance = 0;
    }

    @Override
    public void processPayment(double amount) {
        if (amount <= 0) {
            System.out.println("[ERROR] Invalid payment amount.");
            return;
        }

        balance -= amount;
        System.out.println("[BILLING] Grad payment of PHP " + amount + " received. Remaining: PHP " + balance);
    }

    @Override
    public void applyScholarshipOrGrant(double flatAmount) {
        if (flatAmount < 0) {
            System.out.println("[ERROR] Grant amount cannot be negative.");
            return;
        }
        this.researchGrant = flatAmount;
        System.out.println("[GRANT] Applied research grant of PHP " + flatAmount + " to " + fullName);
    }

    @Override
    public void issueTranscriptOrRecord() {
        System.out.println("=== GRADUATE RECORD: " + fullName + " [" + id + "] ===");
        System.out.println("Thesis: " + thesisTopic + " | Units: " + totalUnits);
        System.out.println("Courses: " + courses);
        System.out.println("Current Balance: PHP " + balance);
    }

    @Override
    public void approveClearance() {
        if (balance <= 0) {
            cleared = true;
            System.out.println("[CLEARANCE] Grad student " + fullName + " is CLEARED.");
        } else {
            cleared = false;
            System.out.println("[CLEARANCE] HOLD: Balance remaining PHP " + balance);
        }
    }
    public String getThesisTopic() {
    return thesisTopic;
}

public void setThesisTopic(String thesisTopic) {
    this.thesisTopic = thesisTopic;
}

}
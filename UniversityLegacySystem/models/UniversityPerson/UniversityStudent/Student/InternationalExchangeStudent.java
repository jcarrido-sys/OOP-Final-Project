package models.UniversityPerson.UniversityStudent.Student;

import models.UniversityPerson.UniversityStudent.UniversityStudent;

public class InternationalExchangeStudent extends UniversityStudent {

    protected String homeUniversity;
    protected String visaStatus;

    public InternationalExchangeStudent(String id, String fullName, String homeUniversity, String visaStatus) {

        super(id, fullName);

        this.homeUniversity = homeUniversity;
        this.visaStatus = visaStatus;
    }

    @Override
    public void registerToSystem() {
        System.out.println("[REG] Exchange Student " + fullName + " from " + homeUniversity + " (Visa: " + visaStatus + ")");
    }

    @Override
    public void enrollCourse(String courseCode, int units) {
        if (!visaStatus.equalsIgnoreCase("ACTIVE")) {
            System.out.println("[ERROR] Cannot enroll. Visa is not ACTIVE.");
            return;
        }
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

        courses.add(courseCode + " (" + units + "u)");
        totalUnits += units;
        System.out.println("[ENROLL] Exchange student enrolled in " + courseCode);
    }

    @Override
    public void dropCourse(String courseCode) {
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).startsWith(courseCode + " (")) {

                String course = courses.get(i);

                int start = course.indexOf("(") + 1;
                int end = course.indexOf("u)");

                int units = Integer.parseInt(
                    course.substring(start, end)
                );

                totalUnits -= units;
                courses.remove(i);

                System.out.println("[DROP] Removed "
                    + courseCode + " from exchange record.");

                return;
            }
        }
        System.out.println("[WARN] Course not found.");
    }

    @Override
    public double calculateTuitionOrStipend() {
        return balance;
    }
    @Override
    public void assessTuition() {
        double adminFee = 5000.0;
        double foreignStudentSurcharge = 7500.0;

        assessedTuition = adminFee + foreignStudentSurcharge;

        balance = assessedTuition;
    }

    @Override
    public void processPayment(double amount) {
        balance -= amount;
        System.out.println("[BILLING] Foreign wire/cash payment of PHP " + amount + ". Remaining: PHP " + balance);
    }

    @Override
    public void applyScholarshipOrGrant(double percentage) {
        balance -= (7500.0 * percentage);
        System.out.println("[GRANT] Applied partner MOU discount to surcharge.");
    }

    @Override
    public void issueTranscriptOrRecord() {
        System.out.println("=== EXCHANGE RECORD: " + fullName + " (" + homeUniversity + ") ===");
        System.out.println("Visa: " + visaStatus + " | Courses: " + courses + " | Due: PHP " + balance);
    }

    @Override
    public void approveClearance() {
        if (balance <= 0 && visaStatus.equalsIgnoreCase("ACTIVE")) {
            cleared = true;
            System.out.println("[CLEARANCE] Exchange student cleared for departure/exams.");
        } else {
            cleared = false;
            System.out.println("[CLEARANCE] HOLD: Check balance or visa status.");
        }
    }
    public String getHomeUniversity() {
    return homeUniversity;
}

public void setVisaStatus(String visaStatus) {
    this.visaStatus = visaStatus;
}
}
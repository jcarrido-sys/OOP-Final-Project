import java.util.ArrayList;
import java.util.Scanner;
import models.UniversityPerson.UniversityPerson;
import models.UniversityPerson.UniversityStaff.ExternalAuditor;
import models.UniversityPerson.UniversityStaff.TeachingAssistant;
import models.UniversityPerson.UniversityStudent.Student.GraduateStudent;
import models.UniversityPerson.UniversityStudent.Student.InternationalExchangeStudent;
import models.UniversityPerson.UniversityStudent.Student.RegularUndergrad;

public class UniversityLegacySystem {

    public static ArrayList<UniversityPerson> database = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        
        database.add(new RegularUndergrad("2026-001", "Maria Santos", "BS Information Technology"));
        database.add(new GraduateStudent("2026-002", "Juan Dela Cruz", "AI in Distributed Systems"));
        database.add(new InternationalExchangeStudent("2026-003", "Kenji Takahashi", "Tokyo Tech", "ACTIVE"));
        database.add(new TeachingAssistant("2026-004", "Elena Reyes", "CS101 - Intro to Programming"));
        database.add(new ExternalAuditor("2026-005", "Carlos Mendoza", "Department of Science and Tech"));

        boolean running = true;

        while (running) {
            System.out.println("\n=======================================================");
            System.out.println("   UNIVERSITY ENROLLMENT & BILLING SYSTEM (LEGACY v1)  ");
            System.out.println("=======================================================");
            System.out.println("1. List All Registered Records");
            System.out.println("2. Register New Person");
            System.out.println("3. Enroll Course / Drop Course");
            System.out.println("4. Assess Tuition / Billing & Apply Grant");
            System.out.println("5. Process Payment");
            System.out.println("6. View Official Record & Check Clearance");
            System.out.println("7. Special Administrative Update");
            System.out.println("0. Exit System");
            System.out.print("Select option: ");

            String choice = scanner.nextLine();

            // MASSIVE IF-ELSE BLOCKS & NAIVE DOWNCASTING EVERYWHERE
            if (choice.equals("1")) {
                for (int i = 0; i < database.size(); i++) {
                    UniversityPerson entity = database.get(i);
                    // Naive downcasting without instanceof checks in unsafe paths or repetitive type checks
                    if (entity instanceof RegularUndergrad) {
                        RegularUndergrad u = (RegularUndergrad) entity;
                        System.out.println(i + ": [UNDERGRAD] " + u.getId() + " - " + u.getFullName() + " (" + u.getProgram() + ")");
                    } else if (entity instanceof GraduateStudent) {
                        GraduateStudent g = (GraduateStudent) entity;
                        System.out.println(i + ": [GRAD] " + g.getId() + " - " + g.getFullName() + " (Thesis: " + g.getThesisTopic() + ")");
                    } else if (entity instanceof InternationalExchangeStudent) {
                        InternationalExchangeStudent ex = (InternationalExchangeStudent) entity;
                        System.out.println(i + ": [EXCHANGE] " + ex.getId() + " - " + ex.getFullName() + " (" + ex.getHomeUniversity() + ")");
                    } else if (entity instanceof TeachingAssistant) {
                        TeachingAssistant ta = (TeachingAssistant) entity;
                        System.out.println(i + ": [TA] " + ta.getId() + " - " + ta.getFullName() + " (Assisting: " + ta.getAssignedCourse() + ")");
                    } else if (entity instanceof ExternalAuditor) {
                        ExternalAuditor au = (ExternalAuditor) entity;
                        System.out.println(i + ": [AUDITOR] " + au.getId() + " - " + au.getFullName() + " (" + au.getOrganization() + ")");
                    }
                }
            } else if (choice.equals("2")) {
                
                System.out.print("Type (1=Undergrad, 2=Grad, 3=Exchange, 4=TA, 5=Auditor): ");
                String type = scanner.nextLine();
                System.out.print("Enter ID: ");
                String id = scanner.nextLine();
                System.out.print("Enter Full Name: ");
                String name = scanner.nextLine();

                if (type.equals("1")) {
                    System.out.print("Enter Degree Program: ");
                    String prog = scanner.nextLine();
                    RegularUndergrad u = new RegularUndergrad(id, name, prog);
                    u.registerToSystem();
                    database.add(u);
                } else if (type.equals("2")) {
                    System.out.print("Enter Thesis Topic: ");
                    String topic = scanner.nextLine();
                    GraduateStudent g = new GraduateStudent(id, name, topic);
                    g.registerToSystem();
                    database.add(g);
                } else if (type.equals("3")) {
                    System.out.print("Enter Home University: ");
                    String uni = scanner.nextLine();
                    String visa = readVisaStatus();
                    InternationalExchangeStudent ex = new InternationalExchangeStudent(id, name, uni, visa);
                    ex.registerToSystem();
                    database.add(ex);
                } else if (type.equals("4")) {
                    System.out.print("Enter Assigned Course to Assist: ");
                    String course = scanner.nextLine();
                    TeachingAssistant ta = new TeachingAssistant(id, name, course);
                    ta.registerToSystem();
                    database.add(ta);
                } else if (type.equals("5")) {
                    System.out.print("Enter External Organization: ");
                    String org = scanner.nextLine();
                    ExternalAuditor au = new ExternalAuditor(id, name, org);
                    au.registerToSystem();
                    database.add(au);
                } else {
                    System.out.println("[ERROR] Unknown type.");
                }
                
            } else if (choice.equals("3")) {
                System.out.print("Option (1=Enroll, 2=Drop): ");
                String option = scanner.nextLine();
                if (option.equals("1")) {
                    UniversityPerson entity = selectEntity();
                    if (entity != null) {
                        System.out.print("Course Code (e.g., IT202): ");
                        String code = scanner.nextLine();
                        System.out.print("Units: ");
                        int units = Integer.parseInt(scanner.nextLine());
                        entity.enrollCourse(code, units);
                        entity.assessTuition();
                    }
                } else if (option.equals("2")) {
                    UniversityPerson entity = selectEntity();
                    if (entity != null) {
                        entity.issueTranscriptOrRecord();
                        System.out.print("Course Code to Drop: ");
                        String code = scanner.nextLine();
                        entity.dropCourse(code);
                        entity.assessTuition();
                    }
                } else {
                    System.out.println("[ERROR] Unknown option.");
                }
            } else if (choice.equals("4")) {
                UniversityPerson entity = selectEntity();
                if (entity != null) {
                    entity.assessTuition();
                    double initialDue = entity.calculateTuitionOrStipend();
                    System.out.println("[ASSESSMENT] Initial Computed Amount: PHP " + initialDue);
                    System.out.print("Apply Grant/Discount? (y/n): ");
                    if (scanner.nextLine().equalsIgnoreCase("y")) {
                        // Inconsistent parameter behavior exposed to caller!
                        double val;
                        if (entity instanceof GraduateStudent) {
                            System.out.print("Enter flat research grant in PHP: ");
                            try {
                                val = Double.parseDouble(scanner.nextLine());
                            } catch (NumberFormatException e) {
                                System.out.println("[ERROR] Invalid value.");
                                continue;
                            }
                            if (val < 0) {
                                System.out.println("[ERROR] Invalid value.");
                                continue;
                            }
                        } else if (entity instanceof TeachingAssistant) {
                            System.out.print("Enter flat TA stipend grant in PHP: ");
                            try {
                                val = Double.parseDouble(scanner.nextLine());
                            } catch (NumberFormatException e) {
                                System.out.println("[ERROR] Invalid value.");
                                continue;
                            }
                            if (val < 0) {
                                System.out.println("[ERROR] Invalid value.");
                                continue;
                            }
                        } else {
                            System.out.print("Enter discount rate (e.g., 0.20 for 20%): ");
                            try {
                                val = Double.parseDouble(scanner.nextLine());
                            } catch (NumberFormatException e) {
                                System.out.println("[ERROR] Invalid value.");
                                continue;
                            }
                            if (val < 0 || val > 1.0) {
                                System.out.println("[ERROR] Invalid value.");
                                continue;
                            }
                        }
                        entity.applyScholarshipOrGrant(val);
                        System.out.println("[ASSESSMENT] Updated Amount: PHP " + entity.calculateTuitionOrStipend());
                        
                    }
                }
            } else if (choice.equals("5")) {
                UniversityPerson entity = selectEntity();
                if (entity != null) {
                    System.out.print("Enter Payment Amount (PHP): ");
                    double amt = Double.parseDouble(scanner.nextLine());
                    entity.processPayment(amt);
                }
            } else if (choice.equals("6")) {
                UniversityPerson entity = selectEntity();
                if (entity != null) {
                    entity.issueTranscriptOrRecord();
                    entity.approveClearance();
                }
            } else if (choice.equals("7")) {
                System.out.print("Enter Record Index to modify special attribute (0 to " + (database.size() - 1) + "): ");
                int idx;
                try {
                    idx = Integer.parseInt(scanner.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("[ERROR] Invalid index.");
                    continue;
                }
                if (idx < 0 || idx >= database.size()) {
                    System.out.println("[ERROR] Invalid index.");
                    continue;
                }     
                UniversityPerson target = database.get(idx);

                System.out.println("1. Update Thesis Topic (Grad Only)");
                System.out.println("2. Update Visa Status (Exchange Only)");
                System.out.println("3. Update Stipend Amount (TA Only)");
                String sub = scanner.nextLine();
                if (sub.equals("1")) {
                    if(target instanceof GraduateStudent){
                        GraduateStudent grad = (GraduateStudent) target;
                        System.out.print("New Thesis Topic: ");
                        grad.setThesisTopic(scanner.nextLine());
                        System.out.println("[SUCCESS] Updated successfully.");
                    } else {
                        System.out.println("[ERROR] Selected entity is not a Graduate Student.");
                    }
                } else if (sub.equals("2")) {
                    if(target instanceof InternationalExchangeStudent){
                        InternationalExchangeStudent ex = (InternationalExchangeStudent) target;
                        ex.setVisaStatus(readVisaStatus());
                        System.out.println("[SUCCESS] Updated successfully.");
                    } else {
                    System.out.println("[ERROR] Selected entity is not an Exchange Student.");
                }
                } else if (sub.equals("3")) {
                    if(target instanceof TeachingAssistant){
                        TeachingAssistant ta = (TeachingAssistant) target;
                        System.out.print("New Monthly Stipend: ");
                        try {
                            double stipend = Double.parseDouble(scanner.nextLine());
                            ta.setMonthlyStipend(stipend);
                            System.out.println("[SUCCESS] Updated successfully.");
                        } catch (NumberFormatException e) {
                            System.out.println("[ERROR] Invalid stipend value.");
                        }
                } else {
                    System.out.println("[ERROR] Selected entity is not a Teaching Assistant.");
        
                }
                } else {
                    System.out.println("[ERROR] Invalid update choice.");
                }
                
            }
             else if (choice.equals("0")) {
                running = false;
                System.out.println("Shutting down University Legacy System...");
            } else {
                System.out.println("[ERROR] Invalid option.");
            }
        }
        scanner.close();
    }
    public static UniversityPerson selectEntity() {
        System.out.print("Enter Record Index (0 to " + (database.size() - 1) + "): ");
        int idx;
        try {
            idx = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Invalid index.");
            return null;
        }
        if (idx < 0 || idx >= database.size()) {
            System.out.println("[ERROR] Invalid index.");
            return null;
        }
        return database.get(idx);
    }

    private static String readVisaStatus() {
        while (true) {
            System.out.print("Visa Status (1=ACTIVE, 2=EXPIRED): ");
            String choice = scanner.nextLine();
            if (choice.equals("1")) {
                return "ACTIVE";
            } else if (choice.equals("2")) {
                return "EXPIRED";
            }
            System.out.println("[ERROR] Invalid visa status. Choose 1 or 2.");
        }
    }
}

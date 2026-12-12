package interfaces.UniversityPerson;
public abstract class UniversityPerson implements RegistrationOperation,    
CourseEnrollmentOperation, BillingOperation, AcademicRecordOperation, ClearanceOperation {

    protected String id;
    protected String fullName;

    public UniversityPerson(String id, String fullName) {
        this.id = id;
        this.fullName = fullName;
    }
}
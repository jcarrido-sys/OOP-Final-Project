package models.UniversityPerson;

import interfaces.AcademicRecordOperation;
import interfaces.BillingOperation;
import interfaces.ClearanceOperation;
import interfaces.CourseEnrollmentOperation;
import interfaces.RegistrationOperation;


public abstract class UniversityPerson implements RegistrationOperation,    
CourseEnrollmentOperation, BillingOperation, AcademicRecordOperation, ClearanceOperation {

    protected String id;
    protected String fullName;

    public UniversityPerson(String id, String fullName) {
        this.id = id;
        this.fullName = fullName;
    }

    public String getId() {
    return id;
}

public String getFullName() {
    return fullName;
}
}
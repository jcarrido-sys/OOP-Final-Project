package models.UniversityPerson.UniversityStudent;
import java.util.ArrayList;

import models.UniversityPerson.UniversityPerson;

public abstract class UniversityStudent extends UniversityPerson {

    protected ArrayList<String> courses = new ArrayList<>();
    protected int totalUnits = 0;
    protected double balance = 0.0;
    protected double assessedTuition = 0.0;
    protected boolean cleared = false;

    public UniversityStudent(String id, String fullName) {
        super(id, fullName);
    }

    
}
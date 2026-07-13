/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package entity;

import java.util.Date;

/**
 * The Intern class represents an internship candidate, inheriting from Candidate.
 *
 * @author tuan
 */
public class Intern extends Candidate {

    //Intern "is a kind of" Employee.
    private String majors;
    private String semester;
    private String universityName;

    /**
     * Default constructor for Intern.
     */
    public Intern() {
    }

    /**
     * Constructs an Intern candidate with specific details.
     *
     * @param candidateID the ID of the candidate
     * @param firstName the first name of the candidate
     * @param lastName the last name of the candidate
     * @param birtDate the birth year of the candidate
     * @param address the address of the candidate
     * @param Phone the phone number of the candidate
     * @param email the email address of the candidate
     * @param type the type of candidate
     * @param majors the major of study of the candidate
     * @param semester the current semester of the candidate
     * @param universityName the university name of the candidate
     */
    public Intern(String candidateID, String firstName, String lastName,
            int birtDate, String address, String Phone, String email, 
            CandidateType type, String majors, String semester, String universityName) {
        // Call super constructor and initialize fields
        super(candidateID, firstName, lastName, birtDate, address, Phone, email, type);
        this.majors = majors;
        this.semester = semester;
        this.universityName = universityName;
    }

    /**
     * Gets the major of the intern.
     *
     * @return the major string
     */
    public String getMajors() {
        return majors;
    }

    /**
     * Sets the major of the intern.
     *
     * @param majors the major to set
     */
    public void setMajors(String majors) {
        this.majors = majors;
    }

    /**
     * Gets the semester of the intern.
     *
     * @return the semester string
     */
    public String getSemester() {
        return semester;
    }

    /**
     * Sets the semester of the intern.
     *
     * @param semester the semester to set
     */
    public void setSemester(String semester) {
        this.semester = semester;
    }

    /**
     * Gets the university name of the intern.
     *
     * @return the university name string
     */
    public String getUniversityName() {
        return universityName;
    }

    /**
     * Sets the university name of the intern.
     *
     * @param universityName the university name to set
     */
    public void setUniversityName(String universityName) {
        this.universityName = universityName;
    }

    /**
     * Returns a string representation of the Intern candidate.
     *
     * @return a formatted string of intern details
     */
    @Override
    public String toString() {
        return "Intern{" + super.toString()+", " + majors + ", " + semester + ", " + universityName + '}';
    }

  
}

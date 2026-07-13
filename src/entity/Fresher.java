/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package entity;

import java.util.Date;

/**
 * The Fresher class represents a fresher candidate who has recently graduated, inheriting from Candidate.
 *
 * @author tuan
 */
public class Fresher extends Candidate {
    //Fresher "is a kind of" Employee.

    private int graduationDate;
    private String graduationRank;
    private String education;

    /**
     * Default constructor for Fresher.
     */
    public Fresher() {
    }

    /**
     * Constructs a Fresher candidate with specific details.
     *
     * @param candidateID the ID of the candidate
     * @param firstName the first name of the candidate
     * @param lastName the last name of the candidate
     * @param birtDate the birth year of the candidate
     * @param address the address of the candidate
     * @param Phone the phone number of the candidate
     * @param email the email address of the candidate
     * @param type the type of candidate
     * @param graduationDate the graduation year of the candidate
     * @param graduationRank the graduation rank/class of the candidate
     * @param education the education degree/university of the candidate
     */
    public Fresher(String candidateID, String firstName, String lastName, int birtDate, String address,
            String Phone, String email, CandidateType type,
            int graduationDate, String graduationRank, String education) {
        // Call super constructor and initialize properties
        super(candidateID, firstName, lastName, birtDate, address, Phone, email, type);
        this.graduationDate = graduationDate;
        this.graduationRank = graduationRank;
        this.education = education;
    }

    /**
     * Gets the graduation date (year).
     *
     * @return the graduation date
     */
    public int getGraduationDate() {
        return graduationDate;
    }

    /**
     * Sets the graduation date (year).
     *
     * @param graduationDate the graduation date to set
     */
    public void setGraduationDate(int graduationDate) {
        this.graduationDate = graduationDate;
    }

    /**
     * Gets the graduation rank.
     *
     * @return the graduation rank
     */
    public String getGraduationRank() {
        return graduationRank;
    }

    /**
     * Sets the graduation rank.
     *
     * @param graduationRank the graduation rank to set
     */
    public void setGraduationRank(String graduationRank) {
        this.graduationRank = graduationRank;
    }

    /**
     * Gets the education level/university.
     *
     * @return the education string
     */
    public String getEducation() {
        return education;
    }

    /**
     * Sets the education level/university.
     *
     * @param education the education string to set
     */
    public void setEducation(String education) {
        this.education = education;
    }

    /**
     * Returns a string representation of the Fresher candidate.
     *
     * @return a formatted string of fresher details
     */
    @Override
    public String toString() {
        return "Fresher{" + super.toString() + ", " + graduationDate + ", " + graduationRank + ", " + education + '}';
    }

}

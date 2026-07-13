/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package entity;

import java.time.LocalDate;
import java.time.Year;
import java.util.ArrayList;
import java.util.Date;

/**
 * The Experience class represents an experienced candidate, inheriting from Candidate.
 *
 * @author tuan
 */
public class Experience extends Candidate {
//Experience "is a kind of" Employee.

    private int expInYear;
    private String proSkill;

    /**
     * Default constructor for Experience.
     */
    public Experience() {
    }

    /**
     * Constructs an Experience candidate with specific details and validates age.
     *
     * @param candidateID the ID of the candidate
     * @param firstName the first name of the candidate
     * @param lastName the last name of the candidate
     * @param birtDate the birth year of the candidate
     * @param address the address of the candidate
     * @param Phone the phone number of the candidate
     * @param email the email address of the candidate
     * @param type the type of candidate
     * @param expInYear the years of experience of the candidate
     * @param proSkill the professional skill of the candidate
     * @throws Exception if age validation fails
     */
    public Experience(String candidateID, String firstName,
            String lastName, int birtDate, String address,
            String Phone, String email, CandidateType type,
            int expInYear, String proSkill) throws Exception {
        // Call super constructor and validate input data
        super(candidateID, firstName, lastName, birtDate, address, Phone, email, type);
        validateAge(birtDate); // Kiểm tra tuổi hợp lệ
        setExpInYear(expInYear);
        setProSkill(proSkill);
    }

    /**
     * Gets the years of experience.
     *
     * @return the years of experience
     */
    public int getExpInYear() {
        return expInYear;
    }

    /**
     * Sets the years of experience.
     *
     * @param expInYear the years of experience to set
     */
    public void setExpInYear(int expInYear) {
        this.expInYear = expInYear;
    }

    /**
     * Gets the professional skill.
     *
     * @return the professional skill string
     */
    public String getProSkill() {
        return proSkill;
    }

    /**
     * Sets the professional skill.
     *
     * @param proSkill the professional skill to set
     */
    public void setProSkill(String proSkill) {
        this.proSkill = proSkill;
    }

    /**
     * Returns a string representation of the Experience candidate.
     *
     * @return a formatted string of experience candidate details
     */
    @Override
    public String toString() {
        return "Experience{" + super.toString() + ", " + expInYear + ", " + proSkill + '}';
    }

    /**
     * Validates that the candidate age is at least 23 years old.
     *
     * @param birthYear the birth year of the candidate
     * @throws Exception if candidate is under 23 years old
     */
    // Hàm kiểm tra tuổi tối thiểu 23
    private void validateAge(int birthYear) throws Exception {
        // Calculate the candidate's age and check if they are at least 23
        int currentYear = Year.now().getValue(); // Lấy năm hiện tại
        int age = currentYear - birthYear;
        if (age < 23) {
            throw new Exception("Candidate must be at least 23 years old.");
        }
    }

}

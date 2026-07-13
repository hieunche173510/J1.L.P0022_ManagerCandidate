/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package entity;

/**
 * The Candidate class represents the core Candidate entity with common properties
 * such as candidateID, firstName, lastName, birthDate, address, phone, email, and type.
 *
 * @author win
 */
public class Candidate {
    //Candidate Id, First Name, Last Name, Birth Date, Address, Phone, Email and Candidate type
    private String candidateID;
    private String firstName;
    private String lastName;
    private int birthDate;
    private String address;
    private String phone;
    private String email;
    private CandidateType type;

    /**
     * Constructs a Candidate with specified details.
     *
     * @param candidateID the ID of the candidate
     * @param firstName the first name of the candidate
     * @param lastName the last name of the candidate
     * @param birtDate the birth year of the candidate
     * @param address the address of the candidate
     * @param Phone the phone number of the candidate
     * @param email the email address of the candidate
     * @param type the type of candidate
     */
    public Candidate(String candidateID, String firstName, String lastName, 
            int birtDate, String address, String Phone, String email, CandidateType type) {
        // Initialize all fields with the parameters provided
        this.candidateID = candidateID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthDate = birtDate;
        this.address = address;
        this.phone = Phone;
        this.email = email;
        this.type = type;
    }

    /**
     * Default constructor for Candidate.
     */
    public Candidate() {
    }

    /**
     * Gets the candidate ID.
     *
     * @return the candidate ID
     */
    public String getCandidateID() {
        return candidateID;
    }

    /**
     * Sets the candidate ID.
     *
     * @param candidateID the candidate ID to set
     */
    public void setCandidateID(String candidateID) {
        this.candidateID = candidateID;
    }

    /**
     * Gets the first name of the candidate.
     *
     * @return the first name
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Sets the first name of the candidate.
     *
     * @param firstName the first name to set
     */
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    /**
     * Gets the last name of the candidate.
     *
     * @return the last name
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * Sets the last name of the candidate.
     *
     * @param lastName the last name to set
     */
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    /**
     * Gets the birth year of the candidate.
     *
     * @return the birth date (year)
     */
    public int getBirthDate() {
        return birthDate;
    }

    /**
     * Sets the birth year of the candidate.
     *
     * @param birtDate the birth date (year) to set
     */
    public void setBirthDate(int birtDate) {
        this.birthDate = birtDate;
    }

    /**
     * Gets the address of the candidate.
     *
     * @return the address
     */
    public String getAddress() {
        return address;
    }

    /**
     * Sets the address of the candidate.
     *
     * @param address the address to set
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Gets the phone number of the candidate.
     *
     * @return the phone number
     */
    public String getPhone() {
        return phone;
    }

    /**
     * Sets the phone number of the candidate.
     *
     * @param Phone the phone number to set
     */
    public void setPhone(String Phone) {
        this.phone = Phone;
    }

    /**
     * Gets the email address of the candidate.
     *
     * @return the email address
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the email address of the candidate.
     *
     * @param email the email address to set
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Gets the type of the candidate.
     *
     * @return the candidate type
     */
    public CandidateType getType() {
        return type;
    }

    /**
     * Sets the type of the candidate.
     *
     * @param type the candidate type to set
     */
    public void setType(CandidateType type) {
        this.type = type;
    }

    /**
     * Returns a string representation of the Candidate object.
     *
     * @return a formatted string of candidate details
     */
    @Override
    public String toString() {
        return "Candidate{" + candidateID + ", " + firstName + ", " + lastName +
                ", " + birthDate + ", " + address + ", " + phone + ", " 
                + email + ", " + type + '}';
    }
    
}

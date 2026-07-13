/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package entity;

/**
 * The CandidateType enum defines the categories of candidates,
 * including Experience, Fresher, and Intern.
 *
 * @author win
 */
public enum CandidateType {
    EXPERIENCE(0, "Experience"), FRESHER(1, "Fresher"), INTERN(2, "Intern");
    private int mode;
    private String value;

    /**
     * Constructor for CandidateType.
     *
     * @param mode the integer value corresponding to the candidate type
     * @param value the descriptive name of the candidate type
     */
    private CandidateType(int mode, String value) {
        this.mode = mode;
        this.value = value;
    }

    /**
     * Retrieves the CandidateType enum based on the integer mode.
     *
     * @param mode the numeric representation of the candidate type
     * @return the corresponding CandidateType
     */
    public static CandidateType getCandidateType(int mode) {
        // Evaluate the mode value to return the correct CandidateType
        switch (mode) {
            case 0:
                return EXPERIENCE;
            case 1:
                return FRESHER;
            case 2:
                return INTERN;
        }
        throw new AssertionError();
    }

    /**
     * Gets the string representation of the candidate type.
     *
     * @return the name value of the candidate type
     */
    public String getValue() {
        return value;
    }

    /**
     * Gets the integer mode representing the candidate type.
     *
     * @return the mode number of the candidate type
     */
    public int getMode() {
        return mode;
    }
    
}

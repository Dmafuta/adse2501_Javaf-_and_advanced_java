package edu.adse2501.classes;

import java.time.LocalDate;

/**
 * The abstract class {@code Person} represents a person with common attributes 
 * or properties such as name, birthdate, gender(binary), and nationality. It provides
 * basic structure for its subclasses and includes getters and setters for these attributes.
 * The class also defines an abstract method {@code getPersonRole()} that must be implemented
 * by any concrete class.
 * 
 * <p>This class can be extended by other classes that represent more specific 
 * types of persons or people (e.g. Student, Employee) by providing additional
 * attributes or behaviors.
 * </p>
 * @author Administrator
 */
public abstract class Person {
    /**
     * The persons full names
     */
    protected String name;
    /**
     * The persons date of birth represented as {@code LocalDate}
     */
    protected LocalDate birthdate;
    /**
     * The persons gender represented as a character (e.g 'M' for male & 'F' for female)
     */
    protected char gender;
    /**
     * The persons nationality.
     */
    protected String nationality;
    
    /**
     * Default constructor for the {@code Person} class
     * <p> Initializes the object with no specific values for the fields. This constructor
     * can be used for subclasses that will set values later using the setters
     * <p>
     */
    public Person(){}

    /**
     * Parameterized constructor for the {@code Person} class
     * @param name the person's full name
     * @param birthdate the persons date of birth as a {@code LocalDate}
     * @param gender the person's binary gender represented as a char
     * @param nationality the person's nationality
     */
    public Person(String name, LocalDate birthdate, char gender, String nationality) {
        this.name = name;
        this.birthdate = birthdate;
        this.gender = gender;
        this.nationality = nationality;
    }

    /**
     * Retrieves or fetch the person's full name(s)
     * @return the persons full name(s)
     */
    public String getName() {
        return name;
    }
    
    /**
     * Sets the person(s) name
     * @param name the full names of the person
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Retrieves the person(s) date of birth
     * @return 
     */
    public LocalDate getBirthdate() {
        return birthdate;
    }

    /**
     * Sets the person(s) date of birth
     * @param birthdate the persons date of birth as a {@LocalDate}
     */
    public void setBirthdate(LocalDate birthdate) {
        this.birthdate = birthdate;
    }

    /**
     * Retrieves the persons gender
     * @return the persons gender as a character
     */
    public char getGender() {
        return gender;
    }

    /**
     * sets the persons gender 
     * @param gender set the persons gender as a character ('M' for male & 'F' for female)
     */
    public void setGender(char gender) {
        this.gender = gender;
    }
    
     /**
     * Retrieves the persons nationality
     * @return the persons nationality as a string
     */
    public String getNationality() {
        return nationality;
    }
    
     /**
     * Sets the persons nationality
     * @param nationality set the nationality of a person as a string
     */
    public void setNationality(String nationality) {
        this.nationality = nationality;
    }
    
    /**
     * Returns the role of the person (e.g "Student", "Employee", "Customer")
     * Each subclass must provide its own role
     * @return 
     */
    public abstract String getPersonRole();

    /**
     * Return a formatted String representation of the person's details.
     * 
     * @return the person's details.
     */
    @Override
    public String toString() {
        return String.format("""
                             Role: %s
                             Name(s): %s
                             Birth Date: %s
                             Gender: %s
                             Nationality: %s""",
                getPersonRole(),
                getName(),
                this.birthdate,
                (getGender() == 'm' || getGender() == 'M' ) ? "Male":"Female",
                this.nationality
        );         
    }
}
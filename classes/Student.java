package edu.adse2501.classes;

import java.time.LocalDate;

/**
 *
 * @author Administrator
 */
public class Student extends Person{
    //TODO: write javadoc for the fields below
    /**
     * 
     */
    protected String regNo;
    /**
     * 
     */
    protected String course;

    /**
     * 
     */
    public Student() {
        super();
    }

    /**
     * 
     * @param regNo
     * @param course
     * @param name
     * @param birthdate
     * @param gender
     * @param nationality 
     */
    public Student(String regNo, String course, String name, LocalDate birthdate, char gender, String nationality) {
        super(name, birthdate, gender, nationality);
        this.regNo = regNo;
        this.course = course;
    }

    /**
     * @return the regNo
     */
    public String getRegNo() {
        return regNo;
    }

    /**
     * @param regNo the regNo to set
     */
    public void setRegNo(String regNo) {
        this.regNo = regNo;
    }

    /**
     * @return the course
     */
    public String getCourse() {
        return course;
    }

    /**
     * @param course the course to set
     */
    public void setCourse(String course) {
        this.course = course;
    } 

    @Override
    public String getPersonRole() {
        return "Student";
    }

    /**
     * Return a formatted String representation of the person's details.
     * 
     * @return the person's details.
     */
    @Override
    public String toString() {
        return String.format(
                        """
                        %s
                        Registration No: %s
                        Course: %s
                        """, 
                super.toString(),
                this.regNo,
                this.course
        );         
    }
}

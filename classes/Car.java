package edu.adse2501.classes;

import java.io.Serializable;

/**
 *
 * @author Administrator
 */
public class Car implements Serializable{
    
    private static long serialVersionUID = 1L; // used for serializable classes
    private String make;
    private String model;
    private int year;

    public Car() { }

    public Car(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
    }

    /**
     * @return the serialVersionUID
     */
    public static long getSerialVersionUID() {
        return serialVersionUID;
    }

    /**
     * @return the make
     */
    public String getMake() {
        return make;
    }

    /**
     * @param make the make to set
     */
    public void setMake(String make) {
        this.make = make;
    }

    /**
     * @return the model
     */
    public String getModel() {
        return model;
    }

    /**
     * @param model the model to set
     */
    public void setModel(String model) {
        this.model = model;
    }

    /**
     * @return the year
     */
    public int getYear() {
        return year;
    }

    /**
     * @param year the year to set
     */
    public void setYear(int year) {
        this.year = year;
    }

    @Override
    public String toString() {
        return String.format("""
                             Car Details
                             ---------------------------------------------------
                             Make:      %s
                             Model:     %s
                             Year:      %d
                             ---------------------------------------------------
                             """, this.getMake(), this.getModel(), this.getYear());
    }  
}

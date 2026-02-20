package edu.adse2501.classes;

/**
 *
 * @author Administrator
 */
public class Drink {
    protected String name;
    protected float volume;

    public Drink() { 
        this.name = ""; 
        this.volume = 0.0f; 
    }

    public Drink(String name, float volume) {
        this.name = name;
        this.volume = volume;
    }

    /**
     * Retrieves the name of the Drink
     * @return the name of the Drink
     */
    public String getName() {
        return name;
    }

    /**
     * Set the name of the Drink
     * @param name the name to set
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Retrieves the volume of the Drink
     * @return the volume of the Drink in Liters
     */
    public float getVolume() {
        return volume;
    }

    /**
     * Set the volume of the Drink in Liters
     * @param volume the volume to set
     */
    public void setVolume(float volume) {
        this.volume = volume;
    }

    /**
     * @return a string formatted details of the drink
     */
    @Override
    public String toString() {
        return String.format("""
                             Drink Details
                             --------------------------------------------------
                             Name: %s
                             Volume in Liters: %.2f
                             --------------------------------------------------
                             """, this.getName(), this.getVolume());
    }
}

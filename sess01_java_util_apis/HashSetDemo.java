package edu.adse2501.sess01_java_util_apis;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * Java program to demonstrate the HashSet class and some of its methods
 * @author Administrator
 */
public class HashSetDemo {
    
    public static void main(String[] args) {
        
        // Create a HashSet of MultiMedia/Design Student names.
        Set<String> designClass = new HashSet<>();
        designClass.add("James");
        designClass.add("Kimani");
        designClass.add("Phillip");
        designClass.add("Getrude");
        designClass.add("Winnie");
        designClass.add("Jane");
        designClass.add("Patrick");
        designClass.add("Anthony");
        designClass.add("Ayden");
        designClass.add("Kevin");
        
        // String array of art Students
        String[] artStudents = {
            "Roocy", "Julius", "Paul", "Amanda", "Kamau", "Leviathan", "Sean",
            "Erick","Joe","Alejandro"
        };
        
        // Create a set from the art class string array
        Set artClass = new HashSet<>(Arrays.asList(artStudents));
        
        // Create a set of all students in the campus
        Set allCampusStudents = new HashSet(designClass);
        
        //Add the Students from the artClass as well
        allCampusStudents(designClass);
        
        // Display all the students in the art class
        displayArtStudents(artClass);
        
        // Display all the Students in the campus
        displayAllStudents(allCampusStudents);
 
    }   

    
    private static void displayDesignStudents(Set designClass)
    {
        // Display the design class details using a for ...each loop : NB Works in java 7 & prior and current versions
        System.out.printf("""
                           The Design class has %d students and their names are:
                           
                           """, designClass.size());
        for(Object obj:designClass)
        {
            System.out.println(obj);
        }
    }
    
    private static void displayArtStudents(Set artClass)
    {
        // Display the details of the art students using functional programming
        //NB: works in java 8 and later versions
        System.out.printf("""
                           The Art class has %d students and their names are:
                           """, artClass.size());
        artClass.forEach((artStudent) ->{ 
            System.out.println(artStudent);
        });
    }
    
    //TODO: Assignment - Write the displayAllStudents (allCampusStudents)
    private static void allCampusStudents(Set<String> designClass) { 
        System.out.println("""
                           """);
    }

    private static void displayAllStudents(Set allCampusStudents) {
        System.out.println("""
                           """);
    }
}

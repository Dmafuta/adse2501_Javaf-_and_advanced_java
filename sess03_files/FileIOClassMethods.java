package edu.adse2501.sess03_files;

import java.io.File;
import java.net.URL;

/**
 * Java program to 
 * @author Administrator
 */
public class FileIOClassMethods {
    // URL to hold the relative path to 
    protected URL url2File = this.getClass().getResource("../../files/read_files.txt");
    
    public static void main(String[] args) {
        // Declare a file object
        File readFile = null;
        
        // Read in the file content with a try catch block
        try{
            readFile = new File(new FileIOClassMethods().url2File.getPath());
            
            // Display some properties of the readFile object
            System.out.println("Properties of the: " + readFile.getName())
                    + " File."
                    + "\n-------------------------------------------------------"
                    + "\nIf the file exists/has been found: " + readFile.exists()
                    + "\nPath to the file: " + readFile.getAbsolutePath()
                    +"\nName of the File: " + readFile.getName()
                    + "\nLenth of the file in bytes: " + readFile.length()
                    + "Whether it's a file: " + readFile.isFile()
                    + "Whether it's a folder/directory: " + readFile.isDirectory()
                    + "\n---------------------------------------------------------";
        }catch(Exception e)
        {  
            System.err.println("The error: " + e.getLocalizedMessage()+ " occurred" );
        }  
}

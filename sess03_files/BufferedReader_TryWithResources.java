package edu.adse2501.sess03_files;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;

/**
 * Java program that demonstrate how to read file content using methods of the 
 * java.ioBufferedReader Class within a try... with resource block
 * @author Administrator
 */
public class BufferedReader_TryWithResources {
    
    // URL to hold the relative path to 
    protected URL url2File = this.getClass().getResource("../../files/read_files.txt");
    
    public static void main(String[] args) throws IOException {
        
        // Use a try... with resources
        try(BufferedReader br = new BufferedReader( new FileReader( new File(
        new BufferedReader_TryWithResources().url2File.getPath()))))
        {
            // Display the content of the file
            String st;
            int n = 1;
            while((st = br.readLine()) != null )
            {
                System.out.printf("Line %d \n %s \n ", n, st);
                n++; //Increment the line counter
            }
        }catch(FileNotFoundException fne)
        {
            System.err.println("""
                               Sorry the file was not found.
                               Please check for type's and ensure you have permissions
                               to access the file and try again
                               """);
        }catch(Exception e)
        {
            System.err.println("The error: " + e.getLocalizedMessage() + " occured!");
        }
    }
}

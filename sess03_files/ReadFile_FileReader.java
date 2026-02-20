package edu.adse2501.sess03_files;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.net.URL;

/**
 *
 * @author Administrator
 */
public class ReadFile_FileReader {
    
    // URL to hold the relative path to 
    protected URL url2File = this.getClass().getResource("../../files/read_files.txt");
    
    public static void main(String[] args) {
        // Use try with resources to automatically close all open handles later
        try(FileReader freader = new FileReader( new File(
            new ReadFile_FileReader().url2File.getPath())))
        {
            int n;
            while((n = freader.read()) != -1)
            {
                // Display the content of the file
                System.out.println((char)n);
            }catch(FileNotFoundException fne)
                    {
                    System.err.println("The error: " + e.getLocalizedMessage( ) + " error: ");
                    }
        }
    }
    
}

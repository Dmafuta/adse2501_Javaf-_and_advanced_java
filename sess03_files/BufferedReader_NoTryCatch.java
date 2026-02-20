package edu.adse2501.sess03_files;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;

/**
 * Java program thta demonstrate how to read file content using methods of the 
 * java.ioBufferedReader without a try catch block
 * @author Administrator
 */
public class BufferedReader_NoTryCatch {
    // URL to hold the relative path to 
    protected URL url2File = this.getClass().getResource("../../files/read_files.txt");
    
    public static void main(String[] args) throws FileNotFoundException, IOException {
        // Declare and Instantiate a File object
        File readFile = new File( new BufferedReader_NoTryCatch().url2File.getPath() );
        
        // Decalare and instantiate a java.io.BufferedReader object
        BufferedReader br = new BufferedReader( new FileReader(readFile));
        
        // Display the content of the file
        System.out.println("The content of the " + readFile.getName() + " are:");
        
        String st;
        int n = 1;
        while((st = br.readLine()) != null)
        {
            System.out.printf("Line %d \n %s \n", n, st);
            n++; // increment the line counter
        }
        
        br.close();
    }  
}

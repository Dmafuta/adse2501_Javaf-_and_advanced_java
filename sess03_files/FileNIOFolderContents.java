package edu.adse2501.sess03_files;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

/**
 * Java program that accepts a directory/folder path from the user, and displays
 * the files and folders in the directory if it exists
 * @author Administrator
 */
public class FileNIOFolderContents {
    private static Path path2Directory;
    
    public static void main(String[] args) {
        // Use
        try(Scanner sc = new Scanner(System.in))
        {
            // Prompt the user for the desired directory
            System.out.println("Please enter the path to the directory whose"
            + " contents you wish to list/display ->");
            
            // Read in the Directory/folder name
            path2Directory = Paths.get(sc.next());
            
            // Display the contents of the Directory/Folder if the path exists
            if(Files.isDirectory(path2Directory))
            {
                System.out.println("The contents of the " + path2Directory + "\n" + "_".repeat(55));
                
                // An object to iterate through the directory contents
                DirectoryStream<Path> directoryStream = Files.newDirectoryStream(path2Directory);
                for(Path path : directoryStream)
                {
                    System.out.println(path);
                }
                System.out.println("-".repeat(55));
            }
            else
                throw new IOException();
        }
    }catch(IOException ioe)
    {
        System.err.println();
    }
}

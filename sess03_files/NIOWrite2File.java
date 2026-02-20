package edu.adse2501.sess03_files;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.List;
import java.util.Scanner;

/**
 * Java program that prompts the user for a String, writes to it to a file, 
 * then read & displays the content of the file using methods of the java.nio
 * classes
 * @author Administrator
 */
public class NIOWrite2File {
    
    // Create a path reference to the file to be written to ('nioreadwrite.txt')
    private static final Path readWriteFile = Paths.get("src/edu/adse2501/files/"
            + "nioreadWrite.txt");
    
    public static void main(String[] args) throws IOException {
         // Use a try... with resource to autoclose resources
        try(Scanner sc = new Scanner(System.in).useDelimeter("\n"))
         {
             // Prompt the user for the string to be written to the nioreadwrite file
             System.out.println("Please enter a message/some text to be "
                    + "written to the file ->");
             String appendString = System.lineSeparator() + sc.nextLine();
             
             // Append the content contents to the file
             Files.write(readWriteFile, appendString.getBytes(), 
                     StandardOpenOption.CREATE, 
                     StandardOpenOption.APPEND);
             System.out.println("Content written to file");
             
             // Read and Display the content from file
             List<String> fileContents = Files.readAllLines(readWriteFile);
             fileContents.forEach((fileContent) -> {
                 System.out.println(fileContent);
             });
         }
    }  
}

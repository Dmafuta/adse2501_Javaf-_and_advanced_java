package edu.adse2501.sess01_java_util_apis;

import edu.adse2501.classes.Student;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Java class that demonstrate some of the concrete classes that implements the List
 * interface from java.util package and some of its 
 * @author Administrator
 */
public class ListDemo {
    public static void main(String[] args) {
        List<String> fruits = new ArrayList<>();
        fruits.add("Apples");
        fruits.add("Oranges");
        fruits.add("Mango");
        fruits.add("Grapes");
        fruits.add("Watermelon");
        fruits.add("Passion Fruit");
        fruits.add("Dragon Fruit");
        fruits.add("Strawberries");
        fruits.add("Bananas");
        fruits.add("Paw Paw");
        fruits.add("Guavas");
        fruits.add("Kiwi Fruits");
        fruits.add("Pineapples");
        fruits.add("Blueberries");
        fruits.add("Grape Fruits");
        fruits.add("Raspberries");
        fruits.add("Peaches");
        fruits.add("Pomegranate");
        fruits.add("Avocado");
        fruits.add("Tomatoes");
        fruits.add("Sweet Melon");
        
        for(String fruit: fruits)
            System.out.println(fruit);
        
        List<Student> javaStudents = new ArrayList<>();
        
        System.out.println("Java Professional Programming Students");
        //Enroll/Add students to the java class
        javaStudents.add(new Student("EICN-001", "Java Proffessional Programming","James Mwangi", LocalDate.of(2005, 8, 29), 'M', "Kenyan"));
        javaStudents.add(new Student("EICN-002", "Java Proffessional Programming","Stephen Muema", LocalDate.of(1990, 11, 25), 'M', "Kenyan"));
        javaStudents.add(new Student("EICN-003", "Java Proffessional Programming","Everlyn Omollo", LocalDate.of(1985, 8, 15), 'F', "Kenyan"));
        javaStudents.add(new Student("EICN-004", "Java Proffessional Programming","Victor Odero", LocalDate.of(205, 8, 25), 'M', "Kenyan"));
        javaStudents.add(new Student("EICN-005", "Java Proffessional Programming", "Esther Masaku", LocalDate.of(1989, 7, 11), 'F', "Kenyan"));
        javaStudents.add(new Student("EICN-006", "Java Proffessional Programming","Grace Naliaka", LocalDate.of(2005, 8, 29), 'M', "Kenyan"));
        javaStudents.add(new Student("EICN-007", "Java Proffessional Programming","Winnie Obel", LocalDate.of(1990, 11, 25), 'F', "Kenyan"));
        javaStudents.add(new Student("EICN-008", "Java Proffessional Programming","Peter Kiprotich", LocalDate.of(1985, 8, 15), 'F', "Kenyan"));
        javaStudents.add(new Student("EICN-009", "Java Proffessional Programming","Victor Odero", LocalDate.of(2004, 8, 25), 'M', "Kenyan"));
        javaStudents.add(new Student("EICN-010", "Java Proffessional Programming", "Ivy Asiko", LocalDate.of(1989, 7, 11), 'F', "Kenyan"));
                
        // Display the details of the above students
        for(Student student:javaStudents)
            System.out.println(student.toString());
        
        // 2. Students drop from the course
        javaStudents.remove(1);
        javaStudents.remove(6);
        
        // Display the number of students left in the class
        System.out.println("After the 2nd and 7th dropped, the class has " + javaStudents.size() + " students ");
        
        // Enroll 3 new students
        javaStudents.add(new Student("EICN-011", "C# Programming", "Sheila Josiah", LocalDate.of(1993 , 8, 04), 'F', "Uganda"));
        javaStudents.add(new Student("EICN-012", "Machine Learning", "Kennedy Onyango", LocalDate.of(2001, 12, 29), 'M', "Rwandese"));
        javaStudents.add(new Student("EICN-013", "F# Programming", "Zeyun Yang", LocalDate.of(1979, 3, 24), 'M', "Chinese"));
        
        // Display the students details using iterator
        
        System.out.println("The final list of students is: ");
//        Iterator<Student> stud = javaStudents.iterator();
//        int n = 0;
//        while(stud.hasNext())
//        {
//            System.out.println("Displaying the details for student: " + (n + 1));
//            System.out.println(stud.hasNext().toString());
//            n++;
//        }
        
        //
        System.out.println("The final number ");
    }
}

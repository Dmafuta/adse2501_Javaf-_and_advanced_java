package edu.adse2501.sess01_java_util_apis;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 *
 * @author Administrator
 */
public class UnmodifiableListDemo {
    public static void main(String[] args) {
        List<String> mutableList = new ArrayList<>();
        mutableList.add("Avocado");
        mutableList.add("Apple");
        mutableList.add("Durian");
        mutableList.add("Cherry");
        
        // Create an modifiable view of the fruitList
        List<String> unmodifiableList = Collections.unmodifiableList(mutableList);
        
        // Try readin the elements(fruit) from unmodifiableList
        System.out.println("The first fruit/element in the unmodifiable list is " + unmodifiableList.get(0));
        
        // Try to add a new fruit(banana) to the unmodifiable list
        try{
            unmodifiableList.add("Banana");
        }catch(UnsupportedOperationException uoe)
        {
            System.err.println("Modification attempt failed due to:\n" +
                    uoe.getLocalizedMessage());
        }
    }
}

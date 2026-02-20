package edu.adse2501.sess02_generics;

import edu.adse2501.classes.Drink;
import edu.adse2501.classes.Fruit;
import java.time.LocalDate;

/**
 *
 * @author Administrator
 */
public class GenericClassInheritanceDemo {
    // main method begins execution
    public static void main(String[] args) {
        // Create a Fruit Object
        Fruit orange = new Fruit("Sweet", 150.0f,"Orange", LocalDate.now().plusDays(7));
        
        // Create an Orange fruit container
        FoodContainer<Fruit> orangeContainer = new FoodContainer<>(orange);
        
        // call/invoke the method from the 'Container' and 'FoodContainer' classes
        orangeContainer.displayItemInfo(); // Display the fruit's details
        orangeContainer.displayExpirationDate(); // Display the Fruit Exp date
        
        // TODO
        //1. Create a Drink Object
        Drink drink = new Drink("Guava Juice", 5.0f);
        
        //2. Create a Juice Container
        DrinkContainer<Drink> drinksContainer = new DrinkContainer<>(drink);
        
        //3. Invoke the methods from the 'Container' and 'DrinkContainer' classes
        drinksContainer.displayItemInfo();
        drinksContainer.displayVolume();
    }
}

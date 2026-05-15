package Project2;
import java.io.File;

public class TestRestaurant1 {
	
    static Restaurant restaurant = new Restaurant("Tasty Bites", 12); // A Restaurant object (name: "Tasty Bites", with a maximum of 12 items).
    public static void main(String[] args) {
		File f = new File("onlineOrder.dat");
		File f2 = new File("Items.dat");

		if( f.exists() && f2.exists() ){
			 restaurant.readAllData();
			}
			else{

		// Creating the items served by the restaurant (MainDishes, Desserts, Drinks, and VeganMainDishes).
        MainDish dish1 = new MainDish("chickenBurger", 25, true);
        MainDish dish2 = new MainDish("meatBurger", 30,  false);
        MainDish dish3 = new MainDish("pasta", 30,  false);
        MainDish dish4 = new MainDish("pizza", 35,  true);

        
        Dessert dessert1 = new Dessert("Cake", 20,  "strawberry");
        Dessert dessert2 = new Dessert("Brownie", 20,  "chocolate");


        Drinks drink1 = new Drinks("cola", 10, "Large");
        Drinks drink2 = new Drinks("orange juice", 10,  "Medium");
        Drinks drink3 = new Drinks("water", 5,  "small");

        
        VeganMainDish veganDish1 = new VeganMainDish("Vegan pasta", 40,  true, true);
        //polymorphism
        MainDish veganDish2 = new VeganMainDish("Falafel Wrap", 18, true, false);
			
		
        // Adding the items served by the restaurant to an array(items).
        restaurant.AddItem(dish1);       restaurant.AddItem(dish2);      restaurant.AddItem(dish3);   restaurant.AddItem(dish4);
        restaurant.AddItem(dessert1);    restaurant.AddItem(dessert2); 
        restaurant.AddItem(drink1);      restaurant.AddItem(drink2);     restaurant.AddItem(drink3);
        restaurant.AddItem(veganDish1);  restaurant.AddItem(veganDish2); 

        restaurant.savaAllInfo();

		}
		FirstFrame frame = new FirstFrame() ;
		frame.setVisible(true);
	
    }
}
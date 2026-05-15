package Project2;
import java.io.Serializable;
public abstract class Items implements Serializable{
	
	protected String name;  // A variable that stores the name of the item.
	protected double price; // A variable that stores the price of the item.
	
    // A constructor 
    public Items (String n, double price) {
	
	  name =n;
	  this.price=price;
	  
    }
  
    // An abstract method that calculates and returns the price of a specific item - it will be implemented in its subclasses -.
    public abstract double calculateCost();
  
    // toString method that returns a string containing the name and price of the item.
    public String toString() {
    	
	  return " item name: " + name + " ,price is:"+ price ;
			  
    }
 
    public String getName() {
    	
	  return name;
    }

	public double getPrice() {
		return price;
	}
    
}

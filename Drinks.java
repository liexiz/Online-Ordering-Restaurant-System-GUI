package Project2;

public class Drinks extends Items{
private String size; // A variable that stores the size of the drink.
	
    // A constructor 
	public Drinks(String n, double price, String size) {
	
	super (n,price);
	this.size= size;
	
	}
	
	// A method that calculates and returns the price of the drink based on its size.
    public double calculateCost() {
    	
    	double total;
    	
    	if (size.equalsIgnoreCase("Large"))  // if the size is large then price will increase by 10
    		total = price + 15;
    	
    	else if
    	 (size.equalsIgnoreCase("Medium"))  // if the size is medium then price will increase by 5
    		total = price + 10;
    	
    	else
    		total = price;                  // if the size is small then price will be the same;
    	
    	return total; 
    	
    }
    	
    	// toString method that returns a string containing the name, price, and size of the drink.
    	 public String toString() {
    		 
    		 return super.toString() + " ,size is:" + size;
    		 
    	 }
}

package Project2;

public class Dessert extends Items {

private String flavor; // A variable that stores the flavor of the dessert.
	
    // A constructor 
	public Dessert ( String n, double price , String flavor) {
		
		super (n, price);
		this.flavor= flavor; 
		
	}
	
	// A method that calculates and returns the price of the dessert based on its flavor.
	public double  calculateCost(){
   	double total;
   	
   	if (flavor.equalsIgnoreCase("strawberry"))
   	total = price + 20;
   	
   	else
   		total =price;
   	
   	return total;
  
	}
	
	// toString method that returns a string containing the name, price, and flavor of the dessert.
	public String toString() {
		
		 return super.toString() + " ,flavor is:" + flavor;
		 
	}
	
}

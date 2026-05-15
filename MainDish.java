package Project2;

public class MainDish extends Items {
protected boolean IsThereVegetables; // A variable that stores whether the Main dish has vegetables or not. 
	
	public MainDish(String n, double price, boolean veg) {
		
		super (n, price);
		IsThereVegetables= veg;
		
	}
	
	// A method that calculates and returns the price of the MainDish based on whether it contains vegetables or not.
	public double calculateCost() {
		
		double total = price;
		if (IsThereVegetables) 
		total += 6;
				          
		return total;
				 
	}
   
	// toString method that returns a string containing the name, price, and whether vegetables are added (addVegetables).
	public String toString() {
		
		return super.toString() +  " ,Contains Vegetables:"+ IsThereVegetables;
		
	}

}

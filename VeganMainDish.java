package Project2;

public class VeganMainDish extends MainDish {
	
	  private boolean isGlutenFree ; // A boolean variable that indicates whether the VeganMainDish is gluten-free.
	     
	    // A constructor 
		public VeganMainDish(String n, double price, boolean veg, boolean isglutenFree) {
			
			super(n, price, veg);
			this.isGlutenFree = isglutenFree;
			
	     }

		// A method that calculates and returns the price of the VeganMainDish.
		public double calculateCost() {
		
	    double total = super.calculateCost();
	    total+= 10;
		return total ;
		
		}

		// toString method that returns a string of veganMainDish information
		public String toString() {
			
	    return super.toString() + ", isglutenFree: " + isGlutenFree;
	    
		}

}

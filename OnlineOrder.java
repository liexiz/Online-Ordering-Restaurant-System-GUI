package Project2;

import java.io.Serializable;

public class OnlineOrder implements Serializable{
	private String CustomerName;  
	private String CustomerMobile;
	private Items [] OrderItem;    // An array that stores the Drinks, Desserts, MainDish, and VeganMainDish ordered by the customer.
	private int nofItems;          // A variable that counts the number of items ordered by the customer.
	
    // A constructor 
	public OnlineOrder(String Name, String Mobile ) {
		
	   CustomerName= Name;
		CustomerMobile= Mobile;
		OrderItem=new Items [12];
		nofItems=0;
		
	}
	
	// A copy constructor 
	public OnlineOrder(OnlineOrder obj) {
		
	    CustomerName = obj.CustomerName;
	    CustomerMobile = obj.CustomerMobile;
	    OrderItem = new Items[12];
	    nofItems = obj.nofItems;
	    
	    for (int i = 0; i < obj.nofItems; i++) {
	    	OrderItem[i] = obj.OrderItem[i]; 
	    }
	    
	}

	// A method that returns a true if the item added in the array and false otherwise
	 public boolean AddItems(Items item) {
		
			 try {
				    if (nofItems >= OrderItem.length) {
				        throw new IndexOutOfBoundsException("Cannot add more items. The order is full.");
				    }

				    OrderItem[nofItems] = item;  
				    nofItems++;             
				    return true;

				} catch (IndexOutOfBoundsException e) {
				    System.out.println("Error: " + e.getMessage());  // Print the error message
				    return false;
				}}

		
		// A method that returns a true if the item is removed from array and false otherwise, by the item name

	 public boolean removeItem(String name) {
		    for (int i = 0; i < nofItems; i++) 
		        if (OrderItem[i].getName().equalsIgnoreCase(name)) {
		        	OrderItem[i] = OrderItem[nofItems - 1]; 
		        	nofItems--;
		            OrderItem[nofItems] = null ; 
		            return true;
		        }
		            return false;
		            }
   
	// A method that returns an item from the (OrderItem) array only if it's matches the provided item name.
	 public Items SearchItem (String itemName) {
		 for (int i=0 ; i< nofItems ; i++)
				if (OrderItem[i].getName().equalsIgnoreCase(itemName)) {
				 return OrderItem[i];
				 }
				 
				 return null;
	 }

	// A method that calculates and returns the total cost of all items in the customer's order.
	 public double calculateTotalCost() {
		 
		    double total = 0;
		    for (int i = 0; i < nofItems; i++) {
		        total += OrderItem[i].calculateCost(); 
		    }
		    return total;
		    
		}

	// toString method that returns a string containing the customer's information.
	 public String toString() {
		 
		    String orderDetails = "Customer Name: " + CustomerName + ", Customer Mobile: " + CustomerMobile +
		    ", Total Cost: " + calculateTotalCost() + "\n" + "Ordered Items:\n";
		    
	        for (int i = 0; i < nofItems; i++) {
	            if (OrderItem[i] != null) { 
	                orderDetails += "  - " + OrderItem[i].toString() + "\n";
	            }
	        }

	        return orderDetails;
	}

	// A getter used to retrieve the customer's name in Restaurant class.
	public String getCustomerName() {
		return CustomerName;
	}

	public int getNofItems() {
		return nofItems;
	}


	

	   
	  

	


}

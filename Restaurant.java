package Project2;
import java.io.* ;

import javax.swing.*;
public class Restaurant implements InputOutputInterface {

	private String restaurantName ;      
	private Items[] items;               // An array that contains the Items (Drinks, Desserts, MainDish, VeganMainDish).
	Node headOnlineOrder;
	private int noI ;              // A variable that counts the number of OnlineOrders.
	int maxOrders = 100;
	
	
	// A constructor.
	public Restaurant ( String restaurantName, int size  ) {
		
		this.restaurantName = restaurantName ;
		headOnlineOrder =null;
		items = new Items [size];
		noI=0;

	}
    
   
	// A method that returns a true if the item is added in the array and false otherwise

	public boolean AddItem (Items item) {
		 if (noI < items.length) 
		 {
			 items[noI]= item;
			 noI++;
			 return true; 
		}
		 
		 return false;
					 		 
	}
	

	
	// A method that returns a true if the item is removed from array and false otherwise , by the name of the item
    public boolean CancelItem (String name) {
		
		for (int i=0 ; i< noI ; i++)
			if (items[i].getName() .equalsIgnoreCase(name))
		{ 
				items [i]= items [noI-1];
				noI--;
				items [noI]= null;
				return true;
		}
		
		return false;	 
		
	}
	
	// A method that searches for an item by name and returns it if found otherwise, returns null.
	public Items SearchItem (String itemName) {
		
		 for (int i=0 ; i< noI ; i++)
			 if (items[i].getName().equalsIgnoreCase(itemName)) {
			 return items[i];}
					 
			 return null;
	}
		 
	 public int CountItems(){
	     if (headOnlineOrder == null)
	     return 0;
	     
	     int count = 0;
	     Node current = headOnlineOrder;
	     
	     while ( current != null){
	     count++ ;
	     current = current.getNext(); }
	      return count;
	      }
	 
	 
	// A method that returns a true if the order is added in the array and false otherwise

	public boolean addOrder ( OnlineOrder o ) {
		 if (CountItems() < maxOrders) 
		 {
			Node n = new Node (o) ;
         n.setNext(headOnlineOrder);
         headOnlineOrder = n;
    
			 return true; 
		}
		 
		 return false;
					 		 
	}
	
	// A method that returns a true if the order is removed from array and false otherwise 

	public boolean cancelOrder(String name) {
		if (headOnlineOrder == null )
			return false;
		  
		if(headOnlineOrder.getData().getCustomerName().equalsIgnoreCase(name)) {
			OnlineOrder temp = headOnlineOrder.getData();
			headOnlineOrder = headOnlineOrder.getNext();

				return true;
		}
		
		Node previous = headOnlineOrder;
		Node current = headOnlineOrder.getNext();
		
		while(current != null ){
			if( current.getData().getCustomerName().equalsIgnoreCase(name)) {
				previous.setNext( current.getNext());
			return true ; }
		else {
			previous = 	previous.getNext();
			current = current.getNext() ; 


		}}
			
		return false;	 
		
	}
	// A method that returns an OnlineOrder object by searching the array (ordersList) for the provided customer's name.
	public OnlineOrder searchOrder(String name) {
		if ( headOnlineOrder == null) 
			return null;
			
			Node current = headOnlineOrder ;
			while(current != null )
			{
			if(current.getData().getCustomerName().equalsIgnoreCase(name))
			return current.getData() ;
			
			current = current.getNext();
			}
			return null ; // if not found
			

		}
		
	public String getItemsNames() {
	    String Items = "";
	    for (int i = 0; i < noI; i++) {
	    	Items +=  "Name: " + items[i].getName() + "\n";
	    	Items +=  "Total cost with extras: " + items[i].calculateCost() + "\n";
	    	Items += "----------------------------------------\n";
	    }
	    return Items;
	}

	// A method that displays items of a specific category along with the cost of each item.
	public void displayCatgory (int num) {  	// num parameter represents the Option menu number the user will choose in the main

		
		System.out.println("-----------------------------------------------------------");
	    for ( int i = 0 ; i < noI ; i++ ) {
	        if ( items[i] instanceof MainDish && num == 1 && !(items[i] instanceof VeganMainDish) ) 
	        	JOptionPane.showMessageDialog(null ,items[i].getName() + " , total Price: " + items[i].calculateCost()) ;
	        
	        if ( items[i] instanceof VeganMainDish && num == 2 )
	        	JOptionPane.showMessageDialog(null , items[i].getName() + " , total Price: " + items[i].calculateCost() );
	        
	        if ( items[i] instanceof Dessert && num == 3 ) 
	        	JOptionPane.showMessageDialog(null , items[i].getName() + " , total Price: " + items[i].calculateCost() );
	        
	        if ( items[i] instanceof Drinks && num == 4 ) 
	        	JOptionPane.showMessageDialog(null , items[i].getName() + " , total Price: " + items[i].calculateCost() );
	        
	       }
	    System.out.println("-----------------------------------------------------------");
	}

    		
	// A method that displays all orders.
	public String toString() {
	    if (headOnlineOrder == null) {
	        return "No orders available.";
	    }

	    String result = "------ Orders List ------\n";
	    Node current = headOnlineOrder;
	    while (current != null) {
	        result = result + current.getData().toString() + "\n";
	        current = current.getNext();
	    }

	    return result;
	} 
	
	public void savaAllInfo(){
		 try{
		File out = new File(fileOutput);
		FileOutputStream fos = new FileOutputStream (out);
		ObjectOutputStream oos = new ObjectOutputStream (fos);
		
		oos.writeObject( headOnlineOrder ) ;
		oos.close();
		
		File out2 = new File("Items.dat");
		FileOutputStream fos2 = new FileOutputStream (out2);
		ObjectOutputStream oos2 = new ObjectOutputStream (fos2);
		oos2.writeInt(noI);
		oos2.writeObject( items ) ; // write array all at once
		oos2.close();
		 } catch( IOException ex){
		 System.out.println(ex.toString());
		 }
		}

	public void readAllData(){
		 try{
		File f = new File(fileOutput);
		FileInputStream ff = new FileInputStream( f);
		ObjectInputStream in= new ObjectInputStream(ff) ;

		headOnlineOrder = (Node ) in.readObject();
		in.close() ;
		File f2 = new File("Items.dat");
		FileInputStream ff2 = new FileInputStream( f2);
		ObjectInputStream in2= new ObjectInputStream(ff2) ;
		noI = in2.readInt() ;
		items = (Items[]) in2.readObject();
		in2.close() ;
		JOptionPane.showMessageDialog(null , "All data in files are loaded.");
		} catch( ClassNotFoundException ex){ System.out.println(ex.toString()); }
		catch( IOException e){ System.out.println(e.toString());}
		}
}

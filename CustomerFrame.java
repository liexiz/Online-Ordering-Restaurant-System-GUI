package Project2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CustomerFrame extends JFrame implements ActionListener {
		
	    JButton addItemButton, removeItemButton , checkOutButton, searchItemButton , backButton, exitButton , viewMenuButton;
	    JPanel panel1 ,panel2 ;
	    JLabel jLabeltitle , label1 , label2 , label3 ;
	    JTextArea textArea;
	    JTextField text1 , text2 , text3;
	    Container contentPane ;
	    OnlineOrder currentOrder ;
	    
	    public CustomerFrame() {
	    	
	    	contentPane = getContentPane();
	    	contentPane.setLayout(null);
	    	
	    	
	        setTitle("Tasty Bites - Reservation & order system");
	        setLocation(200, 100);
	        setResizable(false);
	        setSize(800, 550);
	        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE); 
	        
	        jLabeltitle = new JLabel ("Customer page");
	        jLabeltitle.setFont(new Font ("Segoe UI" , 2, 26));
	        jLabeltitle.setBounds( 50, 20 , 500 , 50);
	        contentPane.add(jLabeltitle);
	        
	        panel1 = new JPanel ();
	        panel1.setBorder(BorderFactory.createTitledBorder("Order"));
	        panel1.setBounds(20, 80 , 350 , 370 );
	        panel1.setLayout(null);
	        contentPane.add(panel1);
	        
	        panel2 = new JPanel ();
	        panel2.setBorder(BorderFactory.createTitledBorder("View menu"));
	        panel2.setBounds(400, 80 , 350 , 420 );
	        panel2.setLayout(null);
	        contentPane.add(panel2);
	        
	        label1 = new JLabel ("Name");
	        label1.setBounds(20 , 20 , 150 , 20 );
	        panel1.add(label1);
	        
	        label2 = new JLabel ("Mobile number");
	        label2.setBounds(20 , 50 , 150 , 20 );
	        panel1.add(label2);
	        
	        label3 = new JLabel ("Item name");
	        label3.setBounds(20 , 80 , 150 , 20 );
	        panel1.add(label3);
	        
	        text1 = new JTextField ();
	        text1.setColumns(10);
	        text1.setBounds(180, 20, 120, 20);
	        panel1.add(text1);
	        
	        text2 = new JTextField ();
	        text2.setColumns(10);
	        text2.setBounds(180, 50, 120, 20);
	        panel1.add(text2);
	        
	        text3 = new JTextField ();
	        text3.setColumns(10);
	        text3.setBounds(180, 80, 120, 20);
	        panel1.add(text3);
	        
	        addItemButton = new JButton ("Add an item");
	        addItemButton.setBounds(20, 170, 200, 30);
	        panel1.add(addItemButton);
	        addItemButton.addActionListener(this);
	        
	        removeItemButton = new JButton ("Cancel an item / order");
	        removeItemButton.setBounds(20, 210, 200, 30);
	        panel1.add(removeItemButton);
	        removeItemButton.addActionListener(this);
	        
	        searchItemButton = new JButton ("Search for an item / order");
	        searchItemButton.setBounds(20, 250, 200, 30);
	        panel1.add(searchItemButton);
	        searchItemButton.addActionListener(this);
	        
	        checkOutButton = new JButton ("Checkout");
	        checkOutButton.setBounds(20, 290, 200, 30);
	        panel1.add(checkOutButton);
	        checkOutButton.addActionListener(this);
	        
	        viewMenuButton = new JButton("View Full Menu");
	        viewMenuButton.setBounds( 75, 325 , 200, 30);
	        panel2.add(viewMenuButton);
	        viewMenuButton.addActionListener(this);
	        
	        backButton = new JButton ("Back");
	        backButton.setBounds(20, 460, 100, 30);
	        contentPane.add(backButton);
	        backButton.addActionListener(this);
	        
	        exitButton = new JButton ("Exit");
	        exitButton.setBounds(130, 460, 100, 30);
	        contentPane.add(exitButton);
	        exitButton.addActionListener(this);
	        
	        textArea = new JTextArea (20, 30);
	        textArea.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
	        
	        // Scrollable text area to display the full menu
	        JScrollPane scrollpane = new JScrollPane (textArea);
			scrollpane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
			scrollpane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
			scrollpane.setBounds(25, 25, 300, 300);
			panel2.add(scrollpane);
	        
	    }
	    
	    public void actionPerformed ( ActionEvent event ) {
	    	
	    	if ( event.getSource().equals( addItemButton )) {
	    		int num ;
	    		String itemName;
	    		Items searchForItem ;
	    		try {
	    			// phone number validation: must be 10 digits and start with "05"
	    			if ( text2.getText().length() != 10 ||  !text2.getText().substring(0,2).equals("05"))
	    				throw new InvalidPhoneNumberException ("Your mobile number is not 10 digits long or does not start with 05");
	    				num = Integer.parseInt (text2.getText());
	    			
	    			 itemName = text3.getText();
	    			 searchForItem = TestRestaurant1.restaurant.SearchItem(itemName);
	    			
	    			// Item must exist in the menu
	    			if (searchForItem == null )
	    				throw new InvalidNameException ("The item that you are trying to order is not in our menu, try again!");
	    			
	    			// Create a new order if the customer does not have one yet
	    			if ( currentOrder == null )
	    				currentOrder = new OnlineOrder(text1.getText() , text2.getText());
	    			
	    			
	    			if (currentOrder.AddItems(searchForItem))
	    			JOptionPane.showMessageDialog(null, "Item added successfully");
	    			
	    		} catch ( NumberFormatException ex ) {
	    			JOptionPane.showMessageDialog(null, "The phone number you entered is not correct, try again!");
	    			return ;
	    		}
	    		catch (InvalidNameException e) {
	                JOptionPane.showMessageDialog(null, e.getMessage());
	    		}
	    		catch (InvalidPhoneNumberException e) {
	                JOptionPane.showMessageDialog(null, e.getMessage());
	    		}
	    		
	    		text1.setText("");
	    		text2.setText("");
	    		text3.setText("");
	    	}
	    	
	    	if (event.getSource().equals(removeItemButton)) {
	    	    String name = text1.getText();
	    	    String itemName = text3.getText();

	    	    if (name.isEmpty()) {
	    	        JOptionPane.showMessageDialog(null, "Please enter your name.");
	    	        return;
	    	    }

	    	    OnlineOrder order = TestRestaurant1.restaurant.searchOrder(name);

	    	    if (order == null) {
	    	    	// If no order exists under the entered name
	    	        JOptionPane.showMessageDialog(null, "No order found under this name.");
	    	        return;
	    	    }

	    	    if (itemName.isEmpty()) {
	    	    	// Cancel entire order if no item is specified
	    	        boolean canceled = TestRestaurant1.restaurant.cancelOrder(name);
	    	        if (canceled) {
	    	            JOptionPane.showMessageDialog(null, "Your order has been canceled.");
	    	            currentOrder = null;
	    	            
	    	        } else {
	    	            JOptionPane.showMessageDialog(null, "Could not cancel the order.");
	    	        }
	    	        
	    	    } else {
	    	    	// Cancel only one item if specified
	    	        Items item = order.SearchItem(itemName);
	    	        if (item == null) {
	    	            JOptionPane.showMessageDialog(null, "Item not found in your order.");
	    	            return;
	    	        }

	    	        boolean removed = order.removeItem(itemName);
	    	        if (removed)
	    	            JOptionPane.showMessageDialog(null, "Item removed from your order.");
	    	        else
	    	            JOptionPane.showMessageDialog(null, "Failed to remove the item.");
	    	    }

	    	    text1.setText("");
	    	    text2.setText("");
	    	    text3.setText("");
	    	}
	    	
	    	if (event.getSource().equals(searchItemButton)) {
	    	    String name = text1.getText();
	    	    String itemName = text3.getText();

	    	    if (name.isEmpty()) {
	    	        JOptionPane.showMessageDialog(null, "Please enter your name.");
	    	        return;
	    	    }

	    	    OnlineOrder order = TestRestaurant1.restaurant.searchOrder(name);
	    	    if (order == null) {
	    	        JOptionPane.showMessageDialog(null, "No order found under this name.");
	    	        return;
	    	    }

	    	    if (itemName.isEmpty()) {
	    	    	// Show entire order if no item is entered
	    	        JOptionPane.showMessageDialog(null, "Order found:\n" + order.toString());
	    	    } else {
	    	        
	    	        Items item = order.SearchItem(itemName);
	    	        if (item != null)
	    	        	//checks if the order has the specified item name
	    	            JOptionPane.showMessageDialog(null, "Item found in your order! \nItem name : " + item.getName() + ", its price is : " + item.getPrice() + " SAR");
	    	        else
	    	            JOptionPane.showMessageDialog(null, "Item not found in your order.");
	    	    }
	    	}
	    	
	    	if (event.getSource().equals(checkOutButton)) {
	    		// Prevent checkout if no items were added
	    	    if (currentOrder == null || currentOrder.getNofItems() == 0) {
	    	        JOptionPane.showMessageDialog(null, "You don't have any items in your order.");
	    	        return;
	    	    }
	    	    
	    	    // Add the current order to the restaurant orders list
	    	    boolean added = TestRestaurant1.restaurant.addOrder(currentOrder);

	    	    if (added) {
	    	        JOptionPane.showMessageDialog(null,"Your order has been placed successfully!\nTotal cost: " +
	    	            currentOrder.calculateTotalCost() + " SAR");
	    	        currentOrder = null;
	    	        
	    	    } else {
	    	        JOptionPane.showMessageDialog(null, "Sorry, we cannot take more orders at the moment.");
	    	    }

	    	    text1.setText("");
	    	    text2.setText("");
	    	    text3.setText("");
	    	}
	    	
	    	if (event.getSource().equals(backButton)) {
	    		// Hide current frame (Customer) and return to main menu
	    		this.setVisible(false);
	    	}
	    	
	    	if (event.getSource().equals(exitButton)) {
	    		// Save any data before exiting
	    		TestRestaurant1.restaurant.savaAllInfo();
	    		JOptionPane.showMessageDialog(this, "All changes were saved\nSee you again!");
				System.exit(0);
	    	}
	    	
	    	if (event.getSource().equals(viewMenuButton)) {
	    		// Load menu items into the scrollable text area
	    	    textArea.setText(TestRestaurant1.restaurant.getItemsNames());
	    	}
	    }
}

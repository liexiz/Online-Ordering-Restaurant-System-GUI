package Project2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class FirstFrame extends JFrame implements ActionListener {

	JButton jButtonCustomer ;
	JButton jButtonAdmin ;
	JButton jButtonExit ;
	
	JLabel jLabeltitle ;
	JLabel Jlabeldesc ;
	JLabel jLabelImage ;
	
	Container contentPane ;
	
	public FirstFrame () {
		 
		
		contentPane = getContentPane();
		contentPane.setLayout(null);
		
		
		setTitle ("Tasty bites - Reservation & order system");
		setLocation (200 , 150);
		setResizable(false);
		setSize(700 , 400);
		// Prevents closing the window with (X) to make sure data is saved through the "Exit" button.
		this.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE); 
		
		// Load and resize the logo image
		ImageIcon icon = new ImageIcon(getClass().getResource("Logo.PNG"));
		Image scaledImage = icon.getImage().getScaledInstance(300, 300, Image.SCALE_SMOOTH); 
		jLabelImage = new JLabel(new ImageIcon(scaledImage));
		jLabelImage.setBounds(350, -5 , 300, 300);
		contentPane.add(jLabelImage);
		
		jLabeltitle = new JLabel ("Welcome to tasty bites!");
		jLabeltitle.setFont(new Font( "SansSerif" , Font.BOLD , 22 ));
		jLabeltitle.setBounds(30, 20, 500, 50);
		contentPane.add(jLabeltitle);
		
		Jlabeldesc = new JLabel ("Fast. Easy. Delicious.");
		Jlabeldesc.setFont(new Font( "SansSerif" , Font.PLAIN , 14 ));
		Jlabeldesc.setBounds(30, 40, 500, 50);
		contentPane.add(Jlabeldesc);
		
		jButtonCustomer = new JButton ("Customer");
		jButtonCustomer.setBounds(30, 100 , 220 , 30);
		contentPane.add(jButtonCustomer);
		jButtonCustomer.addActionListener(this);
		
		jButtonAdmin = new JButton ("Admin");
		jButtonAdmin.setBounds(30, 150 , 220 , 30);
		contentPane.add(jButtonAdmin);
		jButtonAdmin.addActionListener(this);
		
		jButtonExit = new JButton ("Exit");
		jButtonExit.setBounds(30, 200 , 220 , 30);
		contentPane.add(jButtonExit);
		jButtonExit.addActionListener(this);
		
	}
	
	public void actionPerformed ( ActionEvent event ) {
		
		if ( event.getSource().equals( jButtonCustomer )){
			
			//once you click customer`s button it will move to customer`s page
			CustomerFrame cFrame = new CustomerFrame();
			cFrame.setVisible(true);
			
		}
		
		else if ( event.getSource().equals( jButtonAdmin ) ){
			
			// Simple password check to restrict access to the admin section
			String password = "Admin113";
			String str = JOptionPane.showInputDialog("Enter password");
			if ( str.equals(password)) { 
				AdminFrame aFrame = new AdminFrame ();
				aFrame.setVisible(true);
				
			}
			
			else
				
				JOptionPane.showMessageDialog(this, "The password you entered is wrong.");
			
		}
		
		else if ( event.getSource().equals( jButtonExit )) {
			
			// Save all data before exiting
			TestRestaurant1.restaurant.savaAllInfo();
			JOptionPane.showMessageDialog(this, "All changes were saved\nSee you again!");
			System.exit(0);
			
		}
		
	}
	
}

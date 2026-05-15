package Project2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AdminFrame extends JFrame implements ActionListener {

	JButton jButtonDeleteItem ;
	JButton jButtonBack ;
	JButton jButtonExit ;
	JButton jButtonView ;
	
	JLabel jLabeltitle ;
	JLabel jLabel2 ;
	
	JPanel jPanel;
	
	JTextArea textArea ;
	JTextField jTextfield ;
	Container contentPane ;
	
	public AdminFrame () {
		
		contentPane = getContentPane ();
		contentPane.setLayout(null);
		
		setTitle ("Tasty bites - Reservation & order system");
		setLocation (200 , 150);
		setResizable(false);
		setSize(700 , 500);
		this.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		
		jLabeltitle = new JLabel ("Admin page");
		jLabeltitle.setFont(new Font("Segoe UI" , 2 , 26 ));
		jLabeltitle.setBounds( 50, 20 , 500 , 50 );
		contentPane.add(jLabeltitle);
		
		jLabel2 = new JLabel ("Enter the name of the item:");
		jLabel2.setBounds( 50 , 90 , 200 , 20 );
		contentPane.add(jLabel2);
		
		jTextfield = new JTextField ();
		jTextfield.setColumns(10);
		jTextfield.setBounds(50, 130, 120, 20);
		contentPane.add(jTextfield);
		
		jButtonDeleteItem = new JButton("Delete item");
		jButtonDeleteItem.setBounds(50, 170 , 120 , 30 );
		contentPane.add(jButtonDeleteItem);
		jButtonDeleteItem.addActionListener(this);
		
		jButtonBack = new JButton("Back");
		jButtonBack.setBounds(50, 400 , 70 , 30 );
		contentPane.add(jButtonBack);
		jButtonBack.addActionListener(this);
		
		jButtonExit = new JButton("Exit");
		jButtonExit.setBounds(130, 400 , 70 , 30 );
		contentPane.add(jButtonExit);
		jButtonExit.addActionListener(this);
		
		jPanel = new JPanel ();
		jPanel.setBorder(BorderFactory.createTitledBorder("View Orders"));
		jPanel.setBounds(250, 20 , 350 , 420 );
		jPanel.setLayout(null);
		
		textArea = new JTextArea (20 ,30);
		textArea.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
		
		JScrollPane scrollpane = new JScrollPane (textArea);
		scrollpane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
		scrollpane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
		scrollpane.setBounds(25, 25, 300, 330);
		jPanel.add(scrollpane);
		
		jButtonView = new JButton ("View all Orders");
		jButtonView.setBounds(100, 365 , 150 , 30 );
		jPanel.add(jButtonView);
		jButtonView.addActionListener(this);
		
		contentPane.add(jPanel);
		
	}
	
	public void actionPerformed ( ActionEvent event ) {
		
		if ( event.getSource().equals(jButtonDeleteItem) ) {
			
			String item = jTextfield.getText();
			
			if ( TestRestaurant1.restaurant.CancelItem(item))
				JOptionPane.showMessageDialog(this, "The item was deleted successfully");
			
			else
				JOptionPane.showMessageDialog(this, "The item could not be deleted");
			jTextfield.setText("0");
			
		}
		
		else if ( event.getSource().equals(jButtonBack) ) {
			// Return to main page
			this.setVisible(false);
		}
		
		else if ( event.getSource().equals(jButtonExit) ) {
			// Save data
			TestRestaurant1.restaurant.savaAllInfo();
			JOptionPane.showMessageDialog(this, "All changes were saved\nSee you again!");
			System.exit(0);
		}
		
		else if ( event.getSource().equals(jButtonView) ) {
			// Display all current orders
			textArea.setText(TestRestaurant1.restaurant.toString());
		}
	}
}

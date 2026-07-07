import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
class  iHungryBurgerShop{
	
	public static void main (String[] args) {
		iHungryHome home1 = new iHungryHome("iHungryBurgerShop Home");
		home1.setVisible(true);
		
	}
}

class iHungryHome extends JFrame{
	private JButton btnPlaceOrder;
	private JButton btnSearch;
	private JButton btnViewOrders;
	private JButton btnUpdateOrderDetails;
	private JButton btnExit;
	
	iHungryHome(String title){
		setSize(450,300);
		setLocationRelativeTo(null); 
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		
		JLabel titleLabel=new JLabel("Welcome to iHungry Burger Shop");
		titleLabel.setFont(new Font("Serif", Font.ITALIC, 30));
		titleLabel.setHorizontalAlignment(JLabel.CENTER);
		titleLabel.setForeground(Color.RED);
		add("North",titleLabel);
		

		
	
		JPanel panel = new JPanel();

		panel.setLayout(new GridBagLayout());

		GridBagConstraints gbc = new GridBagConstraints();
		gbc.fill = GridBagConstraints.HORIZONTAL;
		
		btnPlaceOrder = new JButton("Place Order");
		gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(btnPlaceOrder, gbc);
        
		btnSearch = new JButton("Search");
		gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(btnSearch, gbc);
        
		btnViewOrders =  new JButton("View Orders");
		gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(btnViewOrders, gbc);
        
		btnUpdateOrderDetails = new JButton("Update Order Details");
		gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(btnUpdateOrderDetails, gbc);
        
		JButton btnExit = new JButton("Exit");
		gbc.gridx = 0;
        gbc.gridy = 4;
        panel.add(btnExit, gbc);

		add(panel);
		//pack();

		
	}
}

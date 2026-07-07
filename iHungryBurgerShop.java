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
		setTitle(title);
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
	
		btnExit.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				System.out.println("Exited...");
				System.exit(1);	//dispose();
			}
		});
		
		btnPlaceOrder.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				PlaceOrder placeOrderPanel = new PlaceOrder("iHungryBurgerShop Place Order");
				placeOrderPanel.setVisible(true);
			}
		});
		btnSearch.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				Search placeOrderPanel = new Search("iHungryBurgerShop Search");
				placeOrderPanel.setVisible(true);
			}
		});
		btnViewOrders.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				ViewOrders placeOrderPanel = new ViewOrders("iHungryBurgerShop View Orders");
				placeOrderPanel.setVisible(true);
			}
		});
		btnUpdateOrderDetails.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				UpdateOrderDetails placeOrderPanel = new UpdateOrderDetails("iHungryBurgerShop Update Order Details");
				placeOrderPanel.setVisible(true);
			}
		});

	}
}

class PlaceOrder extends JFrame{
	PlaceOrder(String title){
		System.out.println("PlaceOrder...");
		setTitle(title);
		setSize(450,300);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
	}
}

class Search extends JFrame{
	Search(String title){
		System.out.println("Search...");
		setTitle(title);
		setSize(450,300);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
	}
}


class ViewOrders extends JFrame{
	ViewOrders(String title){
		System.out.println("ViewOrders...");
		setTitle(title);
		setSize(450,300);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
	}
}

class UpdateOrderDetails extends JFrame{
	UpdateOrderDetails(String title){
		System.out.println("UpdateOrderDetails...");
		setTitle(title);
		setSize(450,300);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
	}
}

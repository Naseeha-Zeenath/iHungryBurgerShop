import javax.swing.*;
import java.awt.*;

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
		setSize(600,400);
		setLocationRelativeTo(null); 
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		
		JLabel titleLabel=new JLabel("Welcome to iHungry Burger Shop");
		titleLabel.setFont(new Font("Serif", Font.ITALIC, 30));
		titleLabel.setHorizontalAlignment(JLabel.CENTER);
		titleLabel.setForeground(Color.RED);
		add("North",titleLabel);

		btnPlaceOrder = new JButton("Place Order");
		btnSearch = new JButton("Search");
		btnViewOrders =  new JButton("View Orders");
		btnUpdateOrderDetails = new JButton("Update Order Details");
		JButton btnExit = new JButton("Exit");
		
		JPanel btnPanel=new JPanel(new GridLayout(4,1,3,3));
	
		JButton[] btns = {btnPlaceOrder,btnSearch,btnViewOrders,btnUpdateOrderDetails,btnViewOrders};
		
		for(int i=0; i<btns.length ; i++){
			
			btns[i].setFont(new Font("",1,10));
			btns[i].setBounds(100, 140, 180, 40);
			btnPanel.add("HORIZONTAL",btns[i]);
		}

		add(btnPanel);
		pack();

		
	}
}

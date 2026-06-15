package oops.polymorphismtopic.compiletime;

// Method Overloadding
public class Amazon 
{
	// UPI payment 
	public void payment(String upi) 
	{
		System.out.println("Payment Done using upi : " + upi);
	}
	
	// Creditcard payment 
	public void payment(String cardNumber,int cvv) 
	{
		System.out.println("Payment Done using Creditcard : " + cardNumber);
	}

	
	// walletBalance payment 
	public void payment(int walletBalance) 
	{
		System.out.println("Payment Done using Wallet : " + walletBalance);
	}

	// cash payment 
	public void payment() 
	{
		System.out.println("Payment Done using Cash on Delivery");
	}

	public static void main(String[] args) 
	{
		Amazon amazon = new Amazon();
		
		amazon.payment();
		amazon.payment(500);
		amazon.payment("rahul@axisBank");
		amazon.payment("123456789", 19999);
	}
}

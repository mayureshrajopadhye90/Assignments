package assignment1;

public class CustomerOrder {

	public static void main(String[] args) 
	{
		boolean hasPlacedOrder = true;  //Change this to false to test the other case
		
		/*
		
		boolean hasPlacedOrder = true; // true or false
        System.out.println("Customer has placed an order: " + hasPlacedOrder);
		
		*/
		
		
		//...................... second way
		
		if (hasPlacedOrder) 
		{
            System.out.println("The customer has placed an order.");
        } else 
        {
            System.out.println("The customer has not placed an order.");
        }

	}

}

package util;

public class CurrencyConverter {
	
	public static final double IOF = 0.06;
	
	public static double amountToBePaid(double dollarPrice, double amount) {
		
		double total = dollarPrice * amount;
		
		total += total * IOF;
		
		return total;
	}
}

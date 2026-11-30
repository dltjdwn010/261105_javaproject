package day19;

public enum Coffee {
	AMERICANO(2000),
	LATTE(3000),
	MOCHA(4500),
	CAPPUCCINO(5000);
	private final int getPrice;
	
	Coffee(int getPrice){
		this.getPrice=getPrice;
	}

	public int getGetPrice() {
		return getPrice;
	}
	
	
}

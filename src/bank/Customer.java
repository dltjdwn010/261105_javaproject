package bank;

public class Customer {
	// 이름, 계좌, 잔액
	private String bank;
	private String name ;
	private int account;
	private int money;
	
	//
	public Customer() {}
	@Override
	public String toString() {
		return "Customer [bank=" + bank + ", name=" + name + ", account=" + account + ", money=" + money + "]";
	}
	public Customer(String name, int account) {
		this.name = name;
		this.account=account;
	}
	public Customer(String bank, String name, int account) {
		this.bank = bank;
		this.name = name;
		this.account=account;
	}
	
	public Customer(String bank, String name, int account, int money) {
		this.bank = bank;
		this.name = name;
		this.account=account;
		this.money=money;
	}
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAccount() {
		return account;
	}

	public void setAccount(int account) {
		this.account = account;
	}

	public int getMoney() {
		return money;
	}

	public void setMoney(int money) {
		this.money = money;
	}

	public String getBank() {
		return bank;
	}

	public void setBank(String bank) {
		this.bank = bank;
	}
	
	
}

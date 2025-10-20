package Bank_;

public class Accounts {
	int id;
	double num;
	String name;
	double balance;
	
	public Accounts(int id, double num, String name, double balance) {
		this.id = id;
		this.num = num;
		this.name = name;
		this.balance = balance;
	}
	
	

	@Override
	public String toString() {
		return "Accounts [id=" + id + ", num=" + num + ", name=" + name + ", balance=" + balance + "]";
	}



	public int getId() {
		return id;
	}

	public double getNum() {
		return num;
	}

	public String getName() {
		return name;
	}

	public double getBalance() {
		return balance;
	}
	
	
	
	
}

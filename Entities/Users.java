package Entities;

public class Users {
    
	private int id;
	private float balance;
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public float getBalance() {
		return balance;
	}
	public void setBalance(float balance) {
		this.balance = balance;
	}
	
	@Override
	public boolean equals(Object o ){
		if (o==null) return false;
		if(!(o instanceof Users)) return false;
		Users u = (Users) o;
		if ( this.id != u.id) return false;
		return true;
	}
	
	
	
	
}

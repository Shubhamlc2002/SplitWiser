//package com.SplitWiser.Entity;
//
//import jakarta.persistence.CascadeType;
//import jakarta.persistence.Entity;
//import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.GenerationType;
//import jakarta.persistence.Id;
//import jakarta.persistence.OneToMany;
//import jakarta.persistence.SequenceGenerator;
//import jakarta.persistence.Table;
//
//
//@Entity
//@Table(name="Transaction")
//@SequenceGenerator(
//	    name = "mySequence",
//	    sequenceName = "User_sequence",
//	    initialValue = 10,
//	    allocationSize = 1
//	)
//public class Transaction {
//	@Id
//	 @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "mySequence")
//	private long id;
//	private  double balance;
//	@OneToMany(cascade = CascadeType.ALL)
//	Users user;
//	public Transaction(double balance, Users user) {
//		
//		this.balance = balance;
//		this.user = user;
//	}
//	public Transaction() {
//		
//	}
//	public double getBalance() {
//		return balance;
//	}
//	public void setBalance(double balance) {
//		this.balance = balance;
//	}
//	public Users getUser() {
//		return user;
//	}
//	public void setUser(Users user) {
//		this.user = user;
//	}
//	@Override
//	public String toString() {
//		return "Transaction [id=" + id + ", balance=" + balance + ", user=" + user + "]";
//	}
//	
//	
//	
//	
//	
//
//}

package com.controller;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import com.model.Account;
import com.model.CurrentAccount;
import com.model.Customer;
import com.model.SavingsAccount;
public class BankingManagementSystem {
	
	Map<String, Customer> customers = new LinkedHashMap<String, Customer>();
	Map<String, Account> accounts = new LinkedHashMap<String, Account>();
	public void createCustomer(String id, String name) {
		if(customers.containsKey(id)) {
			System.err.println("Customer ID Already Exist");
		}else {
			Customer obj = new Customer(id, name);
			customers.put(id, obj);
			System.out.println("Customer Created Successfully...................");
		}
	}
	public void createAccount(String acc_type, String acc_number, String cus_id, double balance) {
		if(customers.containsKey(cus_id)) {
			if(accounts.containsKey(acc_number)) {
				System.err.println("Account number already exist");
			}else {
				if(acc_type.equalsIgnoreCase("Savings")) {
					Customer obj = customers.get(cus_id);
					Account account = new SavingsAccount(acc_number, obj, balance);
					accounts.put(acc_number, account);
					System.out.println("Savings Account Created Successfully");
				}else if(acc_type.equalsIgnoreCase("Current")) {
					Customer obj = customers.get(cus_id);
					Account account = new CurrentAccount(acc_number, obj, balance);
					accounts.put(acc_number, account);
					System.out.println("Current Account Created Successfully");
				}else {
					System.err.println("Invalid account type");
				}
			}
		}else {
			System.err.println("Customer Not Exist");
		}
	}
	public void deposit(String dep_acc_number, double dep_amount) {
		if(accounts.containsKey(dep_acc_number)) {
			Account account = accounts.get(dep_acc_number);
			account.deposit(dep_amount);
			System.out.println("Amount deposited Successfully");
			checkBalance(dep_acc_number);
		}else {
			System.err.println("Invalid Account Number");
		}
	}
	public void withdraw(String wd_acc_number, double wd_amount) {
		if(accounts.containsKey(wd_acc_number)) {
			Account account = accounts.get(wd_acc_number);
			account.withdraw(wd_amount);
			//System.out.println("Amount withdraw Successfully");
			checkBalance(wd_acc_number);
		}else {
			System.err.println("Invalid Account Number");
		}
	}
	public void checkBalance(String chk_acc_number) {
		if(accounts.containsKey(chk_acc_number)) {
			Account account = accounts.get(chk_acc_number);
			System.out.println(account.getBalance());
		}else {
			System.err.println("Invalid Account Number");
		}
	}
	public void viewAccounts() {
		Collection<Account> accs = accounts.values();
		for(Account obj : accs) {
			System.out.println(obj);
		}
	}
	
	
}

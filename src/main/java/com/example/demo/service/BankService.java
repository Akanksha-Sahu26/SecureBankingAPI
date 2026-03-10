package com.example.demo.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.example.demo.model.Customer;
import com.example.demo.model.Transaction;
import com.example.demo.repository.CustomerRepository;
import com.example.demo.repository.TransactionRepository;

import jakarta.transaction.Transactional;

@Service
public class BankService {
	private TransactionRepository trepo ;
	private CustomerRepository crepo;
	@Autowired
	public BankService(TransactionRepository trepo, CustomerRepository crepo) {
		super();
		this.trepo = trepo;
		this.crepo = crepo;
	}
	private String getLoggedInUserEmail()
	{
		Authentication auth=SecurityContextHolder.getContext().getAuthentication();
		return auth.getName();
	}
	@PreAuthorize("hasRole('USER')")
	public String getAccount()
	{
		String emailString=getLoggedInUserEmail();
		Customer customer=crepo.findByEmail(emailString).get();
		return "Account details: [Email: "+emailString+" , Balance: Rs "
        + customer.getBalance()+ ", Account no: "+customer.getId()+"]";	
	}
	@PreAuthorize("hasRole('USER')")
	public String getBalance()
	{
		String emailString=getLoggedInUserEmail();
		Customer customer=crepo.findByEmail(emailString).get();
		return "Available Balance: Rs "+customer.getBalance();
	}
	@PreAuthorize("hasRole('ADMIN')")
	public String getAdminReport()
	{
		return "Admin Panel: All secured reports shown here.";
	}
	@PreAuthorize("hasRole('USER')")
	@Transactional
	public Transaction withdraw(double amount)
	{
		String emailString=getLoggedInUserEmail();
		Customer customer=crepo.findByEmail(emailString).get();
		if(customer.getBalance()<amount)
		{
			throw new RuntimeException("Insufficient balance");
		}
		customer.setBalance(customer.getBalance()- amount);
		crepo.save(customer);
		Transaction transaction=new Transaction(emailString, amount, "WITHDRAWAL", LocalDateTime.now());
		return trepo.save(transaction);
	}
	@PreAuthorize("hasRole('USER')")
	@Transactional
	public Transaction deposit(double amount)
	{
		String emailString=getLoggedInUserEmail();
		Customer customer=crepo.findByEmail(emailString).get();
		customer.setBalance(customer.getBalance()+amount);
		crepo.save(customer);
		Transaction transaction=new Transaction(emailString, amount, "DEPOSIT", LocalDateTime.now());
		return trepo.save(transaction);
	}
	
	@PostAuthorize("returnObject.isEmpty() or returnObject[0].email==authentication.name or hasRole('ADMIN')")
	public List<Transaction> getTransactions(String email)
	{
		return trepo.findByEmail(email);
	}
	
	@PreAuthorize("hasRole('USER')")
	@Transactional
	public String fundTransfer(String toEmail,double amount)
	{
		String emailString=getLoggedInUserEmail();
		Customer sender=crepo.findByEmail(emailString).get();
		if(amount<=0 || sender.getBalance()<amount)
		{
			throw new RuntimeException("Insufficient balance/amount");
		}
		Customer reciver = crepo.findByEmail(toEmail).orElse(null);
		if(reciver==null)
		{
			throw new RuntimeException("The recipient email does not exists.");
		}
		sender.setBalance(sender.getBalance()-amount);
		reciver.setBalance(reciver.getBalance()+amount);
		Transaction transaction1=new Transaction(emailString, amount, "TRANSFER_OUT", LocalDateTime.now());
		Transaction transaction2=new Transaction(toEmail, amount, "TRANSFER_IN", LocalDateTime.now());
		crepo.save(sender);
		crepo.save(reciver);
		trepo.save(transaction1);
		trepo.save(transaction2);
		return "An amount of "+amount+" is transfered from "+emailString+" to "+toEmail+" successfully";
	}
	

}

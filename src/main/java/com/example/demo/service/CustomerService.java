package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.DTO.RegisterRequestDTO;
import com.example.demo.model.Customer;
import com.example.demo.repository.CustomerRepository;

@Service
public class CustomerService {
	private CustomerRepository repo;
	private PasswordEncoder passwordEncoder;
	@Autowired
	public CustomerService(CustomerRepository repo, PasswordEncoder passwordEncoder) {
		super();
		this.repo = repo;
		this.passwordEncoder = passwordEncoder;
	}
	public String registerCustomer(RegisterRequestDTO req)
	{
		if(repo.findByEmail(req.getEmail()).isPresent())
		{
			throw new IllegalArgumentException("User already exists with email: "+req.getEmail());
		}
		Customer customer=new Customer();
		customer.setBalance(req.getBalance());
		customer.setEmail(req.getEmail());
		customer.setRole("ROLE_USER");
		customer.setPwd(passwordEncoder.encode(customer.getPwd()));
		repo.save(customer);
		return "Registration successful for: "+customer.getEmail();
		
	}

}

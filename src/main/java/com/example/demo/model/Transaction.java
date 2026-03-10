package com.example.demo.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Transaction {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private String email;
	private double amount;
	private String type;
	private LocalDateTime timestamp;
	public Transaction(String email,double amount,String type,LocalDateTime timestamp)
	{
		this.email = email;
		this.amount = amount;
		this.type = type;
		this.timestamp = timestamp;
	
	}
	

}

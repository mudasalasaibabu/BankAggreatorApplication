package com.example.demo.Entity;

import java.time.LocalDate;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class Transaction {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
private Long Id;
	@Column(name="transaction_id",nullable=false)
private String transactionId;
	private LocalDate date;
	@Column(nullable=false)
	private Double amount;
	@Column(nullable=false)
	private String discription;
	@Column(nullable=false)
	private String companyName;
	public Long getId() {
		return Id;
	}
	public void setId(Long id) {
		Id = id;
	}
	public String getTransactionId() {
		return transactionId;
	}
	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}
	public LocalDate getDate() {
		return date;
	}
	public void setDate(LocalDate date) {
		this.date = date;
	}
	public Double getAmount() {
		return amount;
	}
	public void setAmount(Double amount) {
		this.amount = amount;
	}
	public String getDiscription() {
		return discription;
	}
	public void setDiscription(String discription) {
		this.discription = discription;
	}
	public String getCompanyName() {
		return companyName;
	}
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}
	public Transaction() {

	}
	public Transaction(String transactionId, LocalDate date, Double amount, String discription,
			String companyName) {
		this.transactionId = transactionId;
		this.date = date;
		this.amount = amount;
		this.discription = discription;
		this.companyName = companyName;
	}
	
}

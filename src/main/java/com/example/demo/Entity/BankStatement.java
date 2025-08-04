package com.example.demo.Entity;

import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name="bank_statement")
public class BankStatement {
	@Id
	@Column(name="statement_id", nullable=false)
	@GeneratedValue(strategy = GenerationType.IDENTITY) 
	private Long statementId;
	@ManyToOne
	@JoinColumn(name="user_id", nullable=false)
	@JsonIgnore
	private User user;
	@ManyToOne
	@JoinColumn(name="company_id", nullable=false)
	@JsonIgnore
	private Company company;
	@ManyToOne
	@JoinColumn(name="branch_id",nullable=false)
	@JsonIgnore
	private Branch branch;
	@Column(name="statement_date", nullable=false)
	private LocalDate statementDate;
	@Column(name="statenment_data", columnDefinition="TEXT")
	private String statementData;
	public Long getStatementId() {
		return statementId;
	}
	public void setStatementId(Long statementId) {
		this.statementId = statementId;
	}
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
	public Company getCompany() {
		return company;
	}
	public void setCompany(Company company) {
		this.company = company;
	}
	public Branch getBranch() {
		return branch;
	}
	public void setBranch(Branch branch) {
		this.branch = branch;
	}
	public LocalDate getStatementDate() {
		return statementDate;
	}
	public void setStatementDate(LocalDate statementDate) {
		this.statementDate = statementDate;
	}
	public String getStatementData() {
		return statementData;
	}
	public void setStatementData(String statementData) {
		this.statementData = statementData;
	}
	public BankStatement() {
	}
	
	
}

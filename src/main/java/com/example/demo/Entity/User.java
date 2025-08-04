package com.example.demo.Entity;

import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name="users")
public class User {
	@Id
	@Column(name="user_id")
	@GeneratedValue(strategy=GenerationType.IDENTITY)
private Long userId;
	@Column(name="user_name",nullable=false)
private String userName;
	@Column(nullable=false)
private String 	email;
	@Column(nullable=false)
	private String password;
	@ManyToOne
	@JoinColumn(name="company_id",nullable=false)
private Company company;
	@OneToMany(mappedBy="user",cascade= CascadeType.ALL, fetch=FetchType.LAZY)
	@JsonIgnore
	private Set<BankStatement> bankStatement;
	public Long getId() {
		return userId;
	}
	public void setId(Long userId) {
		this.userId = userId;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public Company getCompany() {
		return company;
	}
	public void setCompany(Company company) {
		this.company = company;
	}
	public Set<BankStatement> getBankStatement() {
		return bankStatement;
	}
	public void setBankStatement(Set<BankStatement> bankStatement) {
		this.bankStatement = bankStatement;
	}
	public User() {
	}
	
}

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

import com.fasterxml.jackson.annotation.JsonProperty;


@Entity
public class Branch {
	@Id
	@Column(name="branch_id",nullable=false)
	@GeneratedValue(strategy=GenerationType.IDENTITY)
private Long branchId;
	@Column(name="branch_name",nullable=false)
private String branchName;
	@ManyToOne
	@JoinColumn(name="company_id",nullable=false)
	@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
	private Company company;
	@OneToMany(mappedBy="branch",cascade= CascadeType.ALL,fetch=FetchType.LAZY)
	private Set<BankStatement>bankStatement;
	public Long getBranchId() {
		return branchId;
	}
	public void setBranchId(Long branchId) {
		this.branchId = branchId;
	}
	public String getBranchName() {
		return branchName;
	}
	public void setBranchName(String branchName) {
		this.branchName = branchName;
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
	public Branch() {
	}
	
}

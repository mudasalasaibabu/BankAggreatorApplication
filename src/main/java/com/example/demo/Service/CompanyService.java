package com.example.demo.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Company;
import com.example.demo.repositories.CompanyRepository;
@Service
public class CompanyService {
	@Autowired
private CompanyRepository companyRepository;
	public String createCompany(Company company) {
		// TODO Auto-generated method stub
		Optional<Company> existName=companyRepository.findByCompanyName(company.getCompanyName());
		if(existName.isPresent()) {
		 return "Company with name '" + company.getCompanyName() + "' already exists.";
		}
		companyRepository.save(company);
		return "Company created successfully!";
	}
	public Company getCompanyId(Long id) {
		return companyRepository.findById(id).orElse(null);
	}
	public List<Company> getAllCompanyUsers() {
		// TODO Auto-generated method stub
		return companyRepository.findAll();
	}
	

}

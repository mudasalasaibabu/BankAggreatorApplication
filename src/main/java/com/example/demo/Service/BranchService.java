package com.example.demo.Service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Branch;
import com.example.demo.Entity.Company;
import com.example.demo.repositories.BranchRepository;
import com.example.demo.repositories.CompanyRepository;
@Service
public class BranchService {
	@Autowired
	CompanyRepository companyRepiostory;
	@Autowired
	BranchRepository branchRepository;
	public Branch BranchCreate(Branch branch) {
		Company company=companyRepiostory.findById(branch.getCompany().getCompanyId()).orElseThrow(()->new RuntimeException("Company Not Found"));
		branch.setCompany(company);
		return branchRepository.save(branch);
	}
	public Branch getBranchId(Long id) {
		return branchRepository.findById(id).orElse(null);
	}
	public List<Branch> getBranchCompanyId(Long companyId) {
		return branchRepository.findByCompanyCompanyId(companyId);
	}

}

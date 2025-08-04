package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Branch;
import com.example.demo.Service.BranchService;

@RestController
@RequestMapping("/branches")
public class BranchController {
	@Autowired
	BranchService branchService;
	@PostMapping("/create")
public Branch BranchCreate(@RequestBody Branch branch) {
	return branchService.BranchCreate(branch);
}	
	@GetMapping("/{id}")
	public Branch getBranchId(@PathVariable Long id) {
		return branchService.getBranchId(id);
	}
	@PostMapping("/company/{companyId}")
	public List<Branch> getBranchCompanyId(@PathVariable Long companyId){
		return branchService.getBranchCompanyId(companyId);
	}
}

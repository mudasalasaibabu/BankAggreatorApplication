package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Company;
import com.example.demo.Service.CompanyService;

@RestController
@RequestMapping("/companies")
public class CompanyController {
	@Autowired
private CompanyService companyService;
	@PostMapping("/create")
	public ResponseEntity<String> createCompany(@RequestBody Company company) {
		String result=companyService.createCompany(company);
		return new ResponseEntity<>(result, HttpStatus.CREATED);
	}
	@GetMapping("/{id}")
	public ResponseEntity<?> getCompanyId(@PathVariable Long id){
		Company company=companyService.getCompanyId(id);
		if(company==null) {
			return new ResponseEntity<>("Company Not Found ",HttpStatus.NOT_FOUND);
		}
		return new ResponseEntity<>(company,HttpStatus.OK);
}
	@PostMapping("/All")
	public ResponseEntity<List> getAllCompanyUsers(){
		List<Company> company=companyService.getAllCompanyUsers();
		return new ResponseEntity<>(company,HttpStatus.OK);
	}
}

package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Service.BankStatementService;

@RestController
@RequestMapping("/statements")
public class StatementController {
	@Autowired
	private BankStatementService bankStatementService;
	@PostMapping("/generate")
	public String generateStatement(@RequestParam Long userId, @RequestParam Long companyId, @RequestParam Long branchId,@RequestParam int transactionCount,@RequestParam boolean deleteAfterUpload) {
		try {
			return bankStatementService.generateStatement(userId,companyId,branchId,transactionCount,deleteAfterUpload);
		}catch(Exception e) {
			return "Error generating bank statement: "+e.getMessage(); 
		}
	}

}

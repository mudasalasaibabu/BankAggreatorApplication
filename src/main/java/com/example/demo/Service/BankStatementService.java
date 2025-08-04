package com.example.demo.Service;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.BankStatement;
import com.example.demo.Entity.Branch;
import com.example.demo.Entity.Company;
import com.example.demo.Entity.Transaction;
import com.example.demo.Entity.User;
import com.example.demo.repositories.BankStatementRepository;
import com.example.demo.repositories.BranchRepository;
import com.example.demo.repositories.CompanyRepository;
import com.example.demo.repositories.TransactionRepository;
import com.example.demo.repositories.UserRepository;
import com.example.demo.utils.DummyDataGenerator;
@Service
public class BankStatementService {
	private static final String StatementDirectory="C:/BSAStatements";
	@Autowired
	private BankStatementRepository bankStatementRepository;
	@Autowired
	private BranchRepository branchRepository;
	@Autowired
	private CompanyRepository companyRepository;
	@Autowired
	private UserRepository userRepository;
	@Autowired
	private TransactionRepository transactionRepository;
	@Autowired
	private AWSService awsService;
	public String generateStatement(Long userId, Long companyId, Long branchId, int transactionCount,
			boolean deleteAfterUpload) throws IOException{
		User user=userRepository.findById(userId).orElseThrow(()->new IllegalArgumentException("Invalid UserId"));
		Company company=companyRepository.findById(companyId).orElseThrow(()->new IllegalArgumentException("Invalid CompanyId"));
		Branch branch=branchRepository.findById(branchId).orElseThrow(()->new IllegalArgumentException("Invalid BranchId"));
		List<Transaction>transactions=DummyDataGenerator.generateDummyTransactions(transactionCount,company.getCompanyName(),branch.getBranchName());
		String fileName="Company_" + companyId + "_user_" + userId + System.currentTimeMillis() + ".csv";
		String filePath=StatementDirectory+"/"+fileName;
		try(PrintWriter writer=new PrintWriter(new FileWriter(filePath))) {
			writer.println("transaction_id,date,amount,discription,companyName");
			for(Transaction transaction:transactions) {
				writer.printf("%s,%s,%.2f,%s,%s%n",transaction.getTransactionId(),transaction.getDate(),transaction.getAmount(),transaction.getDiscription(),transaction.getCompanyName());
			}
		}
		String fileUrl=awsService.uploadFile(fileName,filePath);
		BankStatement bankStatement = new BankStatement();
        bankStatement.setUser(user);
        bankStatement.setCompany(company);
        bankStatement.setBranch(branch);
        bankStatement.setStatementDate(LocalDate.now());
        bankStatement.setStatementData(fileUrl);
        bankStatementRepository.save(bankStatement);
        if (deleteAfterUpload) {
            new File(filePath).delete();
        }
		return fileUrl;
	}

}

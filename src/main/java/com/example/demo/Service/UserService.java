package com.example.demo.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Company;
import com.example.demo.Entity.User;
import com.example.demo.repositories.CompanyRepository;
import com.example.demo.repositories.UserRepository;
@Service
public class UserService {
	@Autowired
private UserRepository userRepository;
	@Autowired
	private PasswordEncoder passwordEncoder;
	@Autowired
	private CompanyRepository companyRepository;
	public String UserRegistration(User user) {
		if(user.getCompany()==null || user.getCompany().getCompanyId() == null) {
			System.out.println("Company Information IsRequired");
			return "Company Information IsRequired";
		}
	Company company=companyRepository.findById(user.getCompany().getCompanyId()).orElse(null);
	if(company==null) {
		System.out.println("Company Does Not Exist!!");
		return "Company Does Not Exist!!";
	}
	if(userRepository.findByUserName(user.getUserName())!=null) {
		System.out.println("User with UserName "+user.getUserName()+" already exist");
		return "User with UserName "+user.getUserName()+" already exist";
	}
	user.setCompany(company);
	user.setPassword(passwordEncoder.encode(user.getPassword()));
	userRepository.save(user);
	System.out.println("User Registered Successfully with "+user.getUserName());
	return "User Registered Successfully";
	}
	public String UserLogin(String userName, String password) {
		User user=userRepository.findByUserName(userName);
		if(user!=null && passwordEncoder.matches(password, user.getPassword())) {
			System.out.println("User Successfully Login With "+user.getPassword());
			return "User Successfully Login ";
		}else {
            System.out.println("Invalid username or password for user: " + userName);
            return "Invalid username or password.";
        }
	}
	public User getUserById(Long id) {
		return userRepository.findById(id).orElse(null);
	}
	public List<User> getAllUsers() {
		return userRepository.findAll();
	}
	
}

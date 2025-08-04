package com.example.demo.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Entity.Company;
@Repository
public interface CompanyRepository extends JpaRepository<Company,Long>{

	Optional<Company> findByCompanyName(String companyName);


}

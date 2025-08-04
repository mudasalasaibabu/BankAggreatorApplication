package com.example.demo.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.Branch;

public interface BranchRepository  extends JpaRepository<Branch,Long>{

	Branch save(Branch branch);

	List<Branch> findByCompanyCompanyId(Long companyId);

}

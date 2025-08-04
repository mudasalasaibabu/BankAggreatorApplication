package com.example.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.BankStatement;

public interface BankStatementRepository extends JpaRepository<BankStatement,Long>{

}

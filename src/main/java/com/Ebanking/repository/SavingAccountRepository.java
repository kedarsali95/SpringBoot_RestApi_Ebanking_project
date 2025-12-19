package com.Ebanking.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Ebanking.entity.SavingBankAccount;

public interface SavingAccountRepository extends JpaRepository<SavingBankAccount, Long> {


	List<SavingBankAccount> findByActiveFalse();

}
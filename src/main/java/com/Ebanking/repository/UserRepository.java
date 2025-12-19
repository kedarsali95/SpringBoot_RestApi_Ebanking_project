package com.Ebanking.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Ebanking.dto.BankingRole;
import com.Ebanking.entity.SavingBankAccount;
import com.Ebanking.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

	boolean existsByEmailOrMobile(String email, String mobile);
	
	boolean existsByEmail(String email);

	User findByEmail(String email);

	Optional<User> findByBankAccountAccountNumber(Long accountNumber);

	List<User> findByRole(BankingRole user);


}
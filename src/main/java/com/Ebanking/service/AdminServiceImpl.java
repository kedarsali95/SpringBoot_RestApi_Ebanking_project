package com.Ebanking.service;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.Ebanking.Mapper.UserMapper;
import com.Ebanking.dto.BankingRole;
import com.Ebanking.dto.ResponseDto;
import com.Ebanking.entity.BankTransactions;
import com.Ebanking.entity.SavingBankAccount;
import com.Ebanking.entity.User;
import com.Ebanking.exception.DataNotFoundException;
import com.Ebanking.repository.SavingAccountRepository;
import com.Ebanking.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {

	private final SavingAccountRepository savingAccountRepository;
	private final UserRepository userRepository;
	private final UserMapper userMapper;

	@Override
	public ResponseEntity<ResponseDto> getPendingAccounts() {
		List<SavingBankAccount> list = savingAccountRepository.findByActiveFalse();
		if (list.isEmpty())
			throw new DataNotFoundException("No Accounts Pending for Verfication");
		else {
			return ResponseEntity.ok(new ResponseDto("Accounts Found", list));
		}
	}

	@Override
	public ResponseEntity<ResponseDto> getUser(Long accountNumber) {
		User user = userRepository.findByBankAccountAccountNumber(accountNumber)
				.orElseThrow(() -> new DataNotFoundException("No User Details Found"));
		return ResponseEntity.ok(new ResponseDto("User Details Found", userMapper.toDto(user)));
	}

	@Override
	public ResponseEntity<ResponseDto> approveBankAccount(Long accountNumber) {
		SavingBankAccount account = savingAccountRepository.findById(accountNumber)
				.orElseThrow(() -> new DataNotFoundException("No Account Details Found"));
		account.setActive(true);
		savingAccountRepository.save(account);
		return ResponseEntity.ok(new ResponseDto("Account Approved Success", account));
	}

	
	
	@Override
	public ResponseEntity<ResponseDto> getAlluser() {
		List<User> users = userRepository.findByRole(BankingRole.USER);
		if (users.isEmpty())
			throw new DataNotFoundException("No Users Found");
		else
			return ResponseEntity.ok(new ResponseDto("Users Found", userMapper.toDtoList(users)));
	}

	@Override
	public ResponseEntity<ResponseDto> getBankAccount(String email) {
		User user=userRepository.findByEmail(email);
		if(user==null)
			throw new DataNotFoundException("Invalid Email");
		else {
			SavingBankAccount account=user.getBankAccount();
			if(account!=null && account.isActive())
				return ResponseEntity.ok(new ResponseDto("Account Found", account));
			else
				throw new DataNotFoundException("No Account for the User");
		}
	}

	@Override
	public ResponseEntity<ResponseDto> getBankTransactions(Long accountNumber) {
		SavingBankAccount account=savingAccountRepository.findById(accountNumber).orElseThrow(()->new DataNotFoundException("Invalid Account Number"));
		List<BankTransactions> transactions=account.getBankTransactions();
		if(transactions.isEmpty())
			throw new DataNotFoundException("No Transactions Found");
		else 
			return ResponseEntity.ok(new ResponseDto("Transactions Found", transactions));
	}

	@Override
	public ResponseEntity<ResponseDto> blockAccount(Long accountNumber) {
		SavingBankAccount account=savingAccountRepository.findById(accountNumber).orElseThrow(()->new DataNotFoundException("Invalid Account Number"));
		account.setBlocked(true);
		savingAccountRepository.save(account);
		return ResponseEntity.ok(new ResponseDto("Account Blocked Success", account));
	}

	@Override
	public ResponseEntity<ResponseDto> unblockAccount(Long accountNumber) {
		SavingBankAccount account=savingAccountRepository.findById(accountNumber).orElseThrow(()->new DataNotFoundException("Invalid Account Number"));
		account.setBlocked(false);
		savingAccountRepository.save(account);
		return ResponseEntity.ok(new ResponseDto("Account Blocked Success", account));
	}


}
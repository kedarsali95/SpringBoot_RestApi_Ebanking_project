package com.Ebanking.service;




import java.security.Principal;
import java.util.Map;

import org.springframework.http.ResponseEntity;

import com.Ebanking.dto.LoginDto;
import com.Ebanking.dto.OtpDto;
import com.Ebanking.dto.ResetPasswordDto;
import com.Ebanking.dto.ResponseDto;
import com.Ebanking.dto.SavingAccountDto;
import com.Ebanking.dto.TransferDto;
import com.Ebanking.dto.UserDto;

import jakarta.validation.Valid;

public interface UserService {

	ResponseEntity<ResponseDto> register(UserDto dto);

	
	ResponseEntity<ResponseDto> verifyOtp(OtpDto dto);


	ResponseEntity<ResponseDto> resendOtp(String email);


	ResponseEntity<ResponseDto> forgotPassword(String email);


	ResponseEntity<ResponseDto> resetPassword(@Valid ResetPasswordDto dto);
	
	ResponseEntity<ResponseDto> login(LoginDto dto);


	ResponseEntity<ResponseDto> viewSavingsAccount(Principal principal);


	ResponseEntity<ResponseDto> createSavingsAccount(Principal principal, SavingAccountDto accountDto);


	ResponseEntity<ResponseDto> checkBalance(Principal prinicpal);

	ResponseEntity<ResponseDto> deposit(Principal principal, Map<String, Double> map);

	ResponseEntity<ResponseDto> confirmPayment(Double amount, String razorpay_payment_id, Principal principal);

	ResponseEntity<ResponseDto> transfer(Principal principal, TransferDto dto);
}
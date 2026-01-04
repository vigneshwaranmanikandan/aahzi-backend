package com.aahzi.backend.service;

import org.springframework.stereotype.Service;

import com.aahzi.backend.entity.UserPayment;
import com.aahzi.backend.repository.UserPaymentRepository;

@Service
public class UserPaymentService {
	
	private final UserPaymentRepository repository;
	
	public UserPaymentService(UserPaymentRepository repository) {
		this.repository = repository;
	}
	
	public UserPayment save(UserPayment payment) {
		return repository.save(payment);
	}

}

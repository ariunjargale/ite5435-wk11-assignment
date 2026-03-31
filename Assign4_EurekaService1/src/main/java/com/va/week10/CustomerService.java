package com.va.week10;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class CustomerService {

	private final CustomerRepository customerRepository;
	private final WebUserRepository webUserRepository;

	public CustomerService(CustomerRepository customerRepository, WebUserRepository webUserRepository) {
		this.customerRepository = customerRepository;
		this.webUserRepository = webUserRepository;
	}

	public List<Customer> findAll() {
		return customerRepository.findAll();
	}

	public List<WebUser> findAllWebUsers() {
		return webUserRepository.findAll();
	}

	public Customer save(Customer customer, String webUserLoginId) {
		WebUser webUser = webUserRepository.findById(webUserLoginId)
				.orElseThrow(() -> new IllegalArgumentException("WebUser not found: " + webUserLoginId));
		customer.setWebUser(webUser);
		return customerRepository.save(customer);
	}
}

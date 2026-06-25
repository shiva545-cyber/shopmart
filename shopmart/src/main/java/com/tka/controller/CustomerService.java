package com.tka.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tka.dao.CustomerDaoManager;
import com.tka.model.Customer;
@Service
public class CustomerService {
		@Autowired
		CustomerDaoManager customerDao ;
		public void addCustomer(Customer customer) {
		
		customerDao.save(customer);
		System.out.println("inSrvice >> customer added !!!!!1");
	}
		public boolean verifyLoginCred(String usernameReq, String passwordReq) {
			List<Customer> allCustomers = customerDao.findAll();
			
			for(Customer customer : allCustomers) {
				if(customer.getUsername().equals(usernameReq)) {
					if(customer.getPassword().equals(passwordReq)) {
						return true;
					}
				}
			}
			return false;
		}

}

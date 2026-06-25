package com.tka.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tka.model.Customer;

@Repository
public interface CustomerDaoManager extends JpaRepository<Customer, Integer>{
	
	//public void addCustomer(Customer customer) {
		
	//}

}

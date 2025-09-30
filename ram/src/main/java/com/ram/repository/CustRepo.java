package com.ram.repository;

import com.ram.modal.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustRepo extends JpaRepository<Customer,Integer> {
    public List<Customer> findByName(String name);
    public List<Customer> findByEmail(String email);


}

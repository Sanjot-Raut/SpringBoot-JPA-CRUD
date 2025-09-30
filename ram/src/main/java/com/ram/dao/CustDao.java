package com.ram.dao;

import com.ram.modal.Customer;
import com.ram.repository.CustRepo;
import org.hibernate.cfg.Configuration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.SplittableRandom;

@Component
public class CustDao  {
@Autowired
CustRepo custRepo;
    public Customer signup(Customer customer){
        return custRepo.save(customer);
    }
    public List<Customer> get(){
        return custRepo.findAll();
    }
    public List<Customer> getByName(String name){
        return custRepo.findByName(name);
    }
    public List<Customer> getByEmail(String name){
        return custRepo.findByEmail(name);
    }
    public Customer update(Customer customer,int id) {
        for (Customer c : custRepo.findAll())
            if (c.getId() == id) {
                c.setName(customer.getName());
                c.setContact(customer.getContact());
                c.setEmail(customer.getEmail());
                return custRepo.save(c);

            }
        return null;
    }
    public String delete(int id){
         custRepo.deleteById(id);
         return  "Data Deleted ";
    }

    public String deleteAll(){
        custRepo.deleteAll();
        return  "All Data Deleted ";
    }

}

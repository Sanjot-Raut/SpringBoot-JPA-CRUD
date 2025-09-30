package com.ram.service;

import com.ram.dao.CustDao;
import com.ram.modal.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    @Autowired
    CustDao custDao;
    public Customer signup(Customer customer){
        return custDao.signup(customer);
    }
    public List<Customer> get(){
        return custDao.get();
    }
    public List<Customer> getByName(String name){
        return custDao.getByName(name);
    }
    public List<Customer> getByEmail(String name){
        return custDao.getByEmail(name);
    }
    public Customer update(Customer customer,int id) {

        return custDao.update(customer,id);
    }
    public String delete(int id){
        return custDao.delete(id);

    }

    public String deleteAll(){

        return  custDao.deleteAll();
    }
}

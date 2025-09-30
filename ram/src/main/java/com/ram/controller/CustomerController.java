package com.ram.controller;

import com.ram.modal.Customer;
import com.ram.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/")
public class CustomerController {
    @Autowired
    CustomerService customerService;
    @GetMapping
    public String home() {
        return "Welcome to CRUD in SpringBoot!!!";
    }

    @PutMapping("/signup")
    public Customer signup(@RequestBody Customer customer){
        return customerService.signup(customer);
    }

    @GetMapping("/getall")
    public List<Customer> get(){
        return customerService.get();
    }

    @GetMapping("/getbyname/{name}")
    public List<Customer> getByName(@PathVariable String name){
        return customerService.getByName(name);
    }
    @GetMapping("/getbyemail/{email}")
    public List<Customer> getByEmail(@PathVariable String email){
        return customerService.getByEmail(email);
    }
    @PutMapping("/update/{id}")
    public Customer update(@RequestBody Customer customer,@PathVariable int id) {

        return customerService.update(customer,id);
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable int id){
        return customerService.delete(id);

    }

    @DeleteMapping("/deleteall")
    public String deleteAll(){

        return  customerService.deleteAll();
    }
}

package com.cryptography.project.controllers;


import com.cryptography.project.entity.Payment;
import com.cryptography.project.services.PaymentServices;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentServices service;

    public PaymentController(PaymentServices services) {
        this.service = services;
    }

    @PostMapping
    public Payment create(@RequestBody Payment payment){
        return service.save(payment);
    }

    @GetMapping("/{id}")
    public Payment getById(@PathVariable Long id){
        return service.getById(id);
    }

    @GetMapping
    public List<Payment> listAll(){
        return service.getAll();
    }

    @PutMapping("/{id}")
    public Payment update(@PathVariable Long id, @RequestBody Payment paymentData){
        return service.update(id, paymentData);
    }

    @DeleteMapping
    public void delete(@PathVariable Long id){
        service.delete(id);
    }

}

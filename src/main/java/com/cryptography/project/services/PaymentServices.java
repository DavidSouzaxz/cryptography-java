package com.cryptography.project.services;

import com.cryptography.project.entity.Payment;
import com.cryptography.project.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaymentServices {

    private final PaymentRepository repository;

    public PaymentServices(PaymentRepository repository) {
        this.repository = repository;
    }

    public Payment save(Payment payment){
        return repository.save(payment);
    }

    public Payment getById(Long id){
        return repository.findById(id).orElseThrow(() ->
                new RuntimeException("Payment not found with id: " + id));
    }

    public List<Payment> getAll(){
        return repository.findAll();
    }

    public Payment update(Long id, Payment paymentData){
        Payment payment = getById(id);
        payment.setUserDocument(paymentData.getUserDocument());
        payment.setCreditCardToken(paymentData.getCreditCardToken());
        payment.setValue(paymentData.getValue());
        return repository.save(payment);

    }

    public void delete(Long id){

        repository.deleteById(id);
    }

}

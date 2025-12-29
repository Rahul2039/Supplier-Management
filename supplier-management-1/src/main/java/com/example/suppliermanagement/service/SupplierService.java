package com.example.suppliermanagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.suppliermanagement.entity.Supplier;
import com.example.suppliermanagement.repository.SupplierRepository;

@Service
public class SupplierService {

    @Autowired
    private SupplierRepository repository;

    // CREATE
    public Supplier addSupplier(Supplier supplier) {
        return repository.save(supplier);
    }

    // READ ALL
    public List<Supplier> getAllSuppliers() {
        return repository.findAll();
    }

    // UPDATE
    public Supplier updateSupplier(Long id, Supplier supplier) {
        Supplier existing = repository.findById(id).orElse(null);

        if (existing != null) {
            existing.setName(supplier.getName());
            existing.setContact(supplier.getContact());
            return repository.save(existing);
        }
        return null;
    }

    // DELETE
    public void deleteSupplier(Long id) {
        repository.deleteById(id);
    }
}
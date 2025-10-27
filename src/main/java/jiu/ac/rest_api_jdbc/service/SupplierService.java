package jiu.ac.rest_api_jdbc.service;


import jiu.ac.rest_api_jdbc.model.Supplier;
import jiu.ac.rest_api_jdbc.repository.SupplierRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SupplierService {

    @Autowired
    private SupplierRepository supplierRepository;

    public List<Supplier> getAllSuppliers() {
        return supplierRepository.findAll();
    }

    public Supplier getSupplierById(int id) {
        return supplierRepository.findById(id);
    }

    public int addSupplier(Supplier supplier) {
        return supplierRepository.save(supplier);
    }

    public int updateSupplier(Supplier supplier) {
        return supplierRepository.update(supplier);
    }

    public int deleteSupplier(int id) {
        return supplierRepository.delete(id);
    }
}


